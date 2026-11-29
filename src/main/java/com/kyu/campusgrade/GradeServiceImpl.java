package com.kyu.campusgrade;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class GradeServiceImpl extends UnicastRemoteObject
        implements GradeService {

    private final MarkStore markStore;
    private final ConcurrentMap<String, StudentListener> listeners =
            new ConcurrentHashMap<>();

    public GradeServiceImpl() throws RemoteException {
        super();
        this.markStore = new MarkStore();
    }

    @Override
    public void submitMark(String studentId, String unitCode, int mark)
            throws RemoteException {

        markStore.saveMark(studentId, unitCode, mark);

        System.out.println("Mark submitted for student: " + studentId);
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

        RemoteException notificationFailure = null;
        for (var entry : listeners.entrySet()) {
            StudentListener listener = entry.getValue();
            try {
                listener.markPublished(unitCode);
            } catch (RemoteException e) {
                listeners.remove(entry.getKey(), listener);
                System.err.println(
                        "Could not notify student " + entry.getKey()
                                + "; removing the failed subscription."
                );
                if (notificationFailure == null) {
                    notificationFailure = e;
                } else {
                    notificationFailure.addSuppressed(e);
                }
            }
        }

        if (notificationFailure != null) {
            throw notificationFailure;
        }
    }

    @Override
    public void subscribe(String studentId, StudentListener listener)
            throws RemoteException {

        listeners.put(studentId, listener);
        System.out.println(studentId + " subscribed to notifications.");
    }

    @Override
    public void unsubscribe(String studentId) throws RemoteException {
        listeners.remove(studentId);
        System.out.println(studentId + " unsubscribed from notifications.");
    }
}