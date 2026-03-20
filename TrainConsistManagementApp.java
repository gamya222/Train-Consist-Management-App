/**
 * =====================================================
 * MAIN CLASS - TrainConsistManagementApp
 * =====================================================
 *
 * Use Case 1: Initialize Train and Display Consist Summary
 *
 * @author gamya222
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("   Train Consist Management App   ");
        System.out.println("======================================");
        List<String> bogies = new ArrayList<>();
        System.out.println("Train initialized successfully.");
        System.out.println("Initial number of bogies: " + bogies.size());
    }
}