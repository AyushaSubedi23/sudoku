package advancedp.sudoku.model;

import java.util.Collections;
import java.util.List;

public class RandomSolver extends OrderedSolver {
    @Override
    protected List<Integer> candidateOrder() {
        List<Integer> numbers = super.candidateOrder();
        Collections.shuffle(numbers);
        return numbers;
    }
}