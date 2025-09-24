import java.util.*;

public class LambdaFunction {
    protected Integer valueQuantity;
    Random random;
    HashMap<Integer, Integer> testMap = new HashMap<>();

    public void fillMap(Integer valueQuantity) {
        this.valueQuantity = valueQuantity;
        random = new Random();
        for (int i = 0; i < valueQuantity; i++) {
            testMap.put(i, random.nextInt(50));
        }
    }

    public void printMap(HashMap<Integer, Integer> testMap) {
        testMap.forEach((key, value) -> System.out.printf("Key : %s and Value: %s %n", key, value));
    }

    public void findDuplicates(){
        Set<Integer> seenValues = new HashSet<Integer>();
        Set<Integer> duplicateValues = new HashSet<Integer>();

        testMap.forEach((key, value) -> {
            if (seenValues.contains(value)) {
                duplicateValues.add(value);
            } else {
                seenValues.add(value);
            }
        });

        System.out.println("Duplicate values in the hash map are: ");
        duplicateValues.forEach(System.out::println);
    }
}
