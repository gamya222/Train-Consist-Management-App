/**
 * =====================================================
 * MAIN CLASS - TrainConsistManagementApp
 * =====================================================
 *
 * Use Case 2: Add Passenger Bogies to Train
 *
 * @author gamya222
 */

import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" UC2 - Add Passenger Bogies to Train ");
        System.out.println("======================================");
        List<String> passengerBogies = new ArrayList<>();
        passengerBogies.add("Bogie1");
        passengerBogies.add("Bogie2");
        passengerBogies.add("Bogie3");
        System.out.println("Passenger bogies added successfully.");
        System.out.println("Current bogies: " + passengerBogies);
        passengerBogies.remove("Bogie2");
        boolean exists = passengerBogies.contains("Bogie1");
        System.out.println("After removal: " + passengerBogies);
        System.out.println("Does Bogie1 exist? " + exists);
    }
}