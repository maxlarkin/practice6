package task1;

import java.util.List;

public record SortResult(SortingAlgorithm algorithm, List<Integer> source, List<Integer> sorted)
        implements Comparable<SortResult> {

    public SortResult {
        source = List.copyOf(source);
        sorted = List.copyOf(sorted);
    }

    @Override
    public int compareTo(SortResult other) {
        return algorithm.title().compareTo(other.algorithm().title());
    }
}
