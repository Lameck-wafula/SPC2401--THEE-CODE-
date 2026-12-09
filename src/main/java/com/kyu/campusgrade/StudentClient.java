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
    private static final String STUDENT_ID = "STU001";
    private static final String UNIT_CODE = "SPC2401";

    public static void main(String[] args) {
        GradeService service = null;
        StudentNotificationListener listener = null;
        boolean subscribed = false;
        try {
            String host = args.length > 0 ? args[0] : "localhost";
            int port = args.length > 1 ? Integer.parseInt(args[1]) : 1099;
            Registry registry = LocateRegistry.getRegistry(host, port);
            service = (GradeService) registry.lookup("GradeService");
            listener = new StudentNotificationListener();
            service.subscribe(STUDENT_ID, listener);
            subscribed = true;
            System.out.println("Student Client connected. Subscribed as " + STUDENT_ID);
            System.out.println("Press ENTER to check mark, type 'exit' to quit.");
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equalsIgnoreCase("exit")) break;
                int mark = service.getMark(STUDENT_ID, UNIT_CODE);
                if (mark == -1) System.out.println("Mark not yet available for " + UNIT_CODE);
                else System.out.println("Your mark for " + UNIT_CODE + ": " + mark);
                System.out.println("Press ENTER to refresh, type 'exit' to quit.");
            }
        } catch (NotBoundException | IOException e) {
            System.err.println("Student client failed:");
            e.printStackTrace();
        } finally {
            try {
                if (service != null && subscribed) service.unsubscribe(STUDENT_ID);
                if (listener != null) UnicastRemoteObject.unexportObject(listener, true);
            } catch (NoSuchObjectException ignored) {
            } catch (RemoteException e) {
                System.err.println("Cleanup failed:");
                e.printStackTrace();
            }
            System.out.println("Student Client stopped.");
        }
    }
        }
