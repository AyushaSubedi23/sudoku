package advancedp.sudoku.model;

import java.util.ArrayList;
import java.util.List;

public class OrderedSolver extends Solver {
    @Override
    protected List<Integer> candidateOrder() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }
        return numbers;
    }
}