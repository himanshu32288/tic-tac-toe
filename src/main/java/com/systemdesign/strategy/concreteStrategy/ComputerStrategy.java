package com.systemdesign.strategy.concreteStrategy;

import com.systemdesign.entity.Board;
import com.systemdesign.entity.Position;
import com.systemdesign.strategy.PlayerStrategy;

import java.util.List;
import java.util.Random;

/**
 * Simple AI strategy that picks a uniformly random available cell.
 * Demonstrates how the Strategy pattern lets us plug in new player
 * behaviours (e.g. this, or a future MinimaxStrategy) without touching
 * Player/TicTacToe/Board.
 */
public class ComputerStrategy implements PlayerStrategy {
    private final Random random = new Random();

    @Override
    public Position makeMove(Board board) {
        List<Position> available = board.getAvailablePositions();
        return available.get(random.nextInt(available.size()));
    }
}
