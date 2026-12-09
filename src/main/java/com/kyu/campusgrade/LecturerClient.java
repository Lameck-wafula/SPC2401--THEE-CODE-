package com.kyu.campusgrade;

import java.rmi.Naming;
import java.util.Scanner;
import java.util.UUID;

public class LecturerClient {
    public static void main(String[] args) {
        try {
            String host = args.length > 0 ? args[0] : "localhost";
            int port = args.length > 1 ? Integer.parseInt(args[1]) : 1099;
            GradeService service = (GradeService) Naming.lookup(
                    "rmi://" + host + ":" + port + "/GradeService");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Lecturer Client connected.");
            System.out.print("Enter student ID: ");
            String studentId = scanner.nextLine().trim();
            System.out.print("Enter unit code: ");
            String unitCode = scanner.nextLine().trim();
            System.out.print("Enter mark (0-100): ");
            int mark = Integer.parseInt(scanner.nextLine().trim());
            String requestId = UUID.randomUUID().toString();
            service.submitMark(requestId, studentId, unitCode, mark);
            System.out.println("Mark submitted. RequestId: " + requestId);
            System.out.print("Publish marks? (y/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                service.publishMarks(unitCode);
                System.out.println("Marks published for " + unitCode);
            }
            scanner.close();
        } catch (Exception e) {
            System.err.println("Lecturer client failed:");
            e.printStackTrace();
        }
    }
}
