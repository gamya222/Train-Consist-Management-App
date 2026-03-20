/**
 * =====================================================
 * MAIN CLASS - TrainConsistManagementApp
 * =====================================================
 *
 * Use Case 5: Preserve Insertion Order of Bogies (LinkedHashSet)
 *
 * @author gamya222javac
 * @version 5.0
 */

import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" UC5 - Preserve Insertion Order of Bogies ");
        System.out.println("======================================");

        Set<String> formation = new LinkedHashSet<>();

        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("AC");
        formation.add("Cargo");
        formation.add("Guard");

        formation.add("AC");

        System.out.println("Final Train Formation:");
        for (String bogie : formation) {
            System.out.println(bogie);
        }
    }
}