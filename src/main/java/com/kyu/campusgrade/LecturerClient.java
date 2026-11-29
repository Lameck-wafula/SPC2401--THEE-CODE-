package com.kyu.campusgrade;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class LecturerClient {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            GradeService service =
                    (GradeService) registry.lookup("GradeService");

            service.submitMark("ST001", "SPC2401", 90);
            service.submitMark("ST002", "SPC2401", 72);

            System.out.println("Marks submitted successfully.");

            service.publishMarks("SPC2401");

        } catch (Exception e) {
            System.err.println("Lecturer client error:");
            e.printStackTrace();
        }
    }
}