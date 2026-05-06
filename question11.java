package workshop6;

import java.util.HashMap;
import java.util.Map;

public class question11 {
    public static void printMap(HashMap<String, String> map) {
        System.out.println("Country - CapitalList:");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    public static String getCapital(HashMap<String, String> map, String country) {
        return map.get(country);
    }

    // Check if a capital exists
    public static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {
        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal", "Kathmandu");
        countryCapitals.put("India", "New Delhi");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("USA", "Washington D.C.");
        countryCapitals.put("France", "Paris");

        printMap(countryCapitals);

        String country = "Nepal";
        System.out.println("\nCapital of " + country + " is: " +
                getCapital(countryCapitals, country));

        String capitalToCheck = "Paris";

        System.out.println("\nCapital check:");
        if (containsCapital(countryCapitals, capitalToCheck)) {
            System.out.println(capitalToCheck + " exists in the map.");
        } else {
            System.out.println(capitalToCheck + " does NOT exist in the map.");
        }

        System.out.println("\nIterating through map:");
        for (Map.Entry<String, String> entry : countryCapitals.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
        