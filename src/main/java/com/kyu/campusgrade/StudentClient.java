package com.kyu.campusgrade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NoSuchObjectException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class StudentClient {

    private static final String STUDENT_ID = "ST001";
    private static final String UNIT_CODE = "SPC2401";

    public static void main(String[] args) {
        GradeService service = null;
        StudentNotificationListener listener = null;
        boolean subscribed = false;

        try {
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            service =
                    (GradeService) registry.lookup("GradeService");

            listener = new StudentNotificationListener();
            service.subscribe(STUDENT_ID, listener);
            subscribed = true;

            int mark = service.getMark(STUDENT_ID, UNIT_CODE);

            if (mark == -1) {
                System.out.println("No mark found for this unit.");
            } else {
                System.out.println("Student ID: " + STUDENT_ID);
                System.out.println("Unit Code: " + UNIT_CODE);
                System.out.println("Your mark: " + mark);
            }

            System.out.println(
                    "Subscribed for mark notifications. Press Enter to unsubscribe and exit."
            );
            new BufferedReader(new InputStreamReader(System.in)).readLine();
        } catch (NotBoundException | IOException e) {
            System.err.println("Student client error:");
            e.printStackTrace();
        } finally {
            if (subscribed) {
                try {
                    service.unsubscribe(STUDENT_ID);
                } catch (RemoteException e) {
                    System.err.println("Could not unsubscribe student client:");
                    e.printStackTrace();
                }
            }
            if (listener != null) {
                try {
                    UnicastRemoteObject.unexportObject(listener, true);
                } catch (NoSuchObjectException e) {
                    System.err.println("Could not unexport student listener:");
                    e.printStackTrace();
                }
            }
        }
    }

    private static final class StudentNotificationListener
            extends UnicastRemoteObject implements StudentListener {

        private StudentNotificationListener() throws RemoteException {
            super();
        }

        @Override
        public void markPublished(String unitCode) throws RemoteException {
            System.out.println(
                    "Notification: marks for " + unitCode + " have been published."
            );
        }
    }
}
