package Bai2;

import java.util.*;

public class MedicineManager {

    public static List<String> getUniqueSortedMedicines(List<String> medicines) {
        Set<String> uniqueSet = new HashSet<>(medicines);
        List<String> result = new ArrayList<>(uniqueSet);
        Collections.sort(result);
        return result;
    }
    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Paracetamol", "Ibuprofen", "Panadol",
                "Paracetamol", "Aspirin", "Ibuprofen"
        );
        System.out.println("Input: " + input);
        List<String> output = getUniqueSortedMedicines(input);
        System.out.println("Output: " + output);
    }
}