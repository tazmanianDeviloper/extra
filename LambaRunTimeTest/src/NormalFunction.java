import java.util.*;

public class NormalFunction {
    // Number of Values, to be stored in the Hash-Map.
    protected Integer valueQuantity;
    Random random;
    // The map for iterations.
    HashMap<Integer, Integer> testMap = new HashMap<>();

    public void fillMap(Integer valueQuantity) {
        this.valueQuantity = valueQuantity;
        random = new Random();
        for (int i = 0; i < valueQuantity; i++) {
            testMap.put(i, random.nextInt(50));
        }
    }

    public void printMap(HashMap<Integer, Integer> testMap) {
        this.testMap = testMap;
        for (Map.Entry<Integer, Integer> entry : testMap.entrySet()) {

            System.out.printf("Key : %s and Value: %s %n",
                    entry.getKey(),
                    entry.getValue()
            );
        }
    }

    public void findDuplicates(){
        Set<Integer> seenValues = new HashSet<Integer>();
        Set<Integer> duplicateValues = new HashSet<Integer>();

        for (Integer value : testMap.values()) {
            if (seenValues.contains(value)) {
                duplicateValues.add(value);
            } else {
                seenValues.add(value);
            }
        }

        System.out.println("Duplicate values in the hash map are: ");
        for (Integer value : duplicateValues) {
            System.out.println(value);
        }
    }
}
