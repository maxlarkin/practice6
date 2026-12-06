package task1;

import java.util.List;

public class SortService {
    public SortResult sort(SortingAlgorithm algorithm, List<Integer> values) {
        Sorter sorter = switch (algorithm) {
            case SELECTION -> new SelectionSorter();
            case BUBBLE -> new BubbleSorter();
        };
        return new SortResult(algorithm, values, sorter.sort(values));
    }
}
