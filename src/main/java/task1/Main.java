package task1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> input = List.of(5, -2, 9, 1, 5);
        SortService service = new SortService();
        List<SortResult> results = new ArrayList<>();

        for (SortingAlgorithm algorithm : SortingAlgorithm.values()) {
            results.add(service.sort(algorithm, input));
        }
        Collections.sort(results);

        System.out.println("Исходные значения: " + input);
        for (SortResult result : results) {
            System.out.printf("%s (%s): %s%n",
                    result.algorithm().title(),
                    result.algorithm().complexity(),
                    result.sorted());
        }
    }
}
