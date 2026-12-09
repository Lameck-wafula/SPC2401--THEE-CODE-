package com.kyu.campusgrade;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GradeServiceImpl extends UnicastRemoteObject
        implements GradeService {
    private final MarkStore markStore;
    private final ConcurrentMap<String, StudentListener> listeners =
            new ConcurrentHashMap<>();
    private final ConcurrentMap<String, Long> leaseExpiry =
            new ConcurrentHashMap<>();
    private final Set<String> seenRequestIds = ConcurrentHashMap.newKeySet();
    private final ExecutorService notifyPool =
            Executors.newFixedThreadPool(20);
    private static final long LEASE_TIME = 2L * 24 * 60 * 60 * 1000;

    public GradeServiceImpl() throws RemoteException {
        super();
        this.markStore = new MarkStore();
    }

    @Override
    public void submitMark(String studentId, String unitCode, int mark)
            throws RemoteException {
        String requestId = studentId + "-" + unitCode + "-" + System.nanoTime();
        submitMark(requestId, studentId, unitCode, mark);
    }

    @Override
    public void submitMark(String requestId, String studentId, String unitCode, int mark)
            throws RemoteException {
        if (requestId == null || requestId.isEmpty()) {
            throw new IllegalArgumentException("Request ID is required.");
        }
        if (!seenRequestIds.add(requestId)) {
            System.out.println("Duplicate request ignored: " + requestId);
            return;
        }
        try {
            markStore.saveMark(studentId, unitCode, mark);
            System.out.println("Mark submitted for student: " + studentId);
        } catch (IllegalArgumentException e) {
            seenRequestIds.remove(requestId);
            throw e;
        }
    }

    @Override
    public int getMark(String studentId, String unitCode)
            throws RemoteException {
        return markStore.findMark(studentId, unitCode)
                .map(MarkRecord::getMark)
                .orElse(-1);
    }

    @Override
    public void publishMarks(String unitCode) throws RemoteException {
        System.out.println("Marks published for unit: " + unitCode);
        long now = System.currentTimeMillis();
        for (var entry : listeners.entrySet()) {
            String studentId = entry.getKey();
            StudentListener listener = entry.getValue();
            Long expiry = leaseExpiry.get(studentId);
            if (expiry != null && now > expiry) {
                listeners.remove(studentId);
                leaseExpiry.remove(studentId);
                System.out.println("Lease expired for student: " + studentId);
                continue;
            }
            notifyPool.submit(() -> {
                try {
                    listener.markPublished(unitCode);
                } catch (RemoteException e) {
                    listeners.remove(studentId, listener);
                    leaseExpiry.remove(studentId);
                    System.err.println("[" + System.currentTimeMillis() + "] Could not notify student " + studentId + "; removing the failed subscription.");
                }
            });
        }
    }

    @Override
    public void subscribe(String studentId, StudentListener listener)
            throws RemoteException {
        listeners.put(studentId, listener);
        leaseExpiry.put(studentId, System.currentTimeMillis() + LEASE_TIME);
        System.out.println(studentId + " subscribed to notifications.");
    }

    @Override
    public void unsubscribe(String studentId) throws RemoteException {
        listeners.remove(studentId);
        leaseExpiry.remove(studentId);
        System.out.println(studentId + " unsubscribed from notifications.");
    }
        }
