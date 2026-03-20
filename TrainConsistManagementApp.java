/**
 * =====================================================
 * MAIN CLASS - TrainConsistManagementApp
 * =====================================================
 *
 * Use Case 4: Maintain Ordered Bogie Consist (LinkedList)
 *
 * @author gamya222
 * @version 4.0
 */

import java.util.LinkedList;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" UC4 - Maintain Ordered Bogie Consist ");
        System.out.println("======================================");

        LinkedList<String> trainConsist = new LinkedList<>();

        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        trainConsist.add(2, "Pantry"); // index 2

        trainConsist.removeFirst();
        trainConsist.removeLast();
        System.out.println("Final Train Consist:");
        for (String bogie : trainConsist) {
            System.out.println(bogie);
        }
    }
}