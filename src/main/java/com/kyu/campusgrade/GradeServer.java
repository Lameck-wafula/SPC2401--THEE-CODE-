package com.kyu.campusgrade;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GradeServer {
    public static void main(String[] args) {
        try {
            String host = args.length > 0 ? args[0] : "localhost";
            int port = args.length > 1 ? Integer.parseInt(args[1]) : 1099;
            Registry registry = LocateRegistry.createRegistry(port);
            GradeService service = new GradeServiceImpl();
            registry.rebind("GradeService", service);
            System.out.println("KYUCampusGrade Server is running.");
            System.out.println("RMI Registry started on port " + port);
            System.out.println("GradeService is ready for connections.");
        } catch (Exception e) {
            System.err.println("Server startup failed:");
            e.printStackTrace();
        }
    }
}
