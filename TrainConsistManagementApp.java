/**
 * =====================================================
 * MAIN CLASS - TrainConsistManagementApp
 * =====================================================
 *
 * Use Case 3: Track Unique Bogie IDs (HashSet)
 *
 * @author gamya222
 * @version 3.0
 */

import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" UC3 - Track Unique Bogie IDs ");
        System.out.println("======================================");
        Set<String> bogies = new HashSet<>();
        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");
        bogies.add("BG104");
        bogies.add("BG101");
        bogies.add("BG102");
        System.out.println("Unique Bogie IDs:");
        for (String b : bogies) {
            System.out.println(b);
        }
    }
}