package task1;

public enum SortingAlgorithm {
    SELECTION("Сортировка выбором", "O(n^2)"),
    BUBBLE("Пузырьковая сортировка", "O(n^2)");

    private final String title;
    private final String complexity;

    SortingAlgorithm(String title, String complexity) {
        this.title = title;
        this.complexity = complexity;
    }

    public String title() {
        return title;
    }

    public String complexity() {
        return complexity;
    }
}
