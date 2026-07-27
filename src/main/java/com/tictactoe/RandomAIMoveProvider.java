package com.tictactoe;

import java.util.List;
import java.util.Random;

/** Picks a uniformly random available cell. Baseline AI difficulty. */
public final class RandomAIMoveProvider implements MoveProvider {
    private final Random random;

    public RandomAIMoveProvider() {
        this(new Random());
    }

    public RandomAIMoveProvider(Random random) {
        this.random = random;
    }

    @Override
    public Cell nextMove(Board board, Symbol self) {
        List<Cell> available = board.availableCells();
        return available.get(random.nextInt(available.size()));
    }
}
