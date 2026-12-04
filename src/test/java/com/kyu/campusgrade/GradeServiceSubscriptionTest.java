package com.kyu.campusgrade;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeServiceSubscriptionTest {

    private GradeServiceImpl service;
    private final List<RecordingListener> listeners = new ArrayList<>();

    @BeforeEach
    void setUp() throws RemoteException {
        service = new GradeServiceImpl();
    }

    @AfterEach
    void tearDown() throws Exception {
        for (RecordingListener listener : listeners) {
            UnicastRemoteObject.unexportObject(listener, true);
        }
        UnicastRemoteObject.unexportObject(service, true);
    }

    @Test
    void shouldNotifySubscribedStudentWhenMarksArePublished()
            throws RemoteException {
        RecordingListener listener = createListener();
        service.subscribe("ST001", listener);

        service.publishMarks("SPC2401");

        assertEquals(List.of("SPC2401"), listener.publishedUnits);
    }

    @Test
    void shouldNotNotifyStudentAfterUnsubscribing() throws RemoteException {
        RecordingListener listener = createListener();
        service.subscribe("ST001", listener);
        service.unsubscribe("ST001");

        service.publishMarks("SPC2401");

        assertEquals(List.of(), listener.publishedUnits);
    }

    private RecordingListener createListener() throws RemoteException {
        RecordingListener listener = new RecordingListener();
        listeners.add(listener);
        return listener;
    }

    private static final class RecordingListener
            extends UnicastRemoteObject implements StudentListener {

        private final List<String> publishedUnits = new CopyOnWriteArrayList<>();

        private RecordingListener() throws RemoteException {
            super();
        }

        @Override
        public void markPublished(String unitCode) {
            publishedUnits.add(unitCode);
        }
    }
}
