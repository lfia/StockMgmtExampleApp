package proj;

import java.util.List;

public class Tools {

    public static boolean isStringNumericDouble(String strToCheck) {
        if (strToCheck == null) {
            return false;
        }

        // Try and parse the string into a double, if it fails then it's not a Double
        try {
            double d = Double.parseDouble(strToCheck);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }


    public static boolean isStringNumericInteger(String strToCheck) {
        if (strToCheck == null) {
            return false;
        }

        // Try and parse the string into a integer, if it fails then it's not an Integer
        try {
            double d = Integer.parseInt(strToCheck);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }

    public static boolean printInformationToFilepath(List<Product> listOfProducts, String fileName) {

        // Create basic csv

        // Populate csv with products
        Boolean result = false;
        return result;
    }

}
