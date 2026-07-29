package com.tictactoe.service.impl;

import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.Symbol;
import com.tictactoe.service.GameEngine;
import com.tictactoe.service.MoveProvider;
import com.tictactoe.service.WinChecker;

import java.util.List;

/**
 * Optimal-play AI via minimax with alpha-beta pruning. Only used for small
 * boards (3x3 classic game) where full game-tree search is tractable; falls
 * back to {@link RandomAIMoveProvider} otherwise. Demonstrates that a higher
 * "difficulty" strategy plugs in via the same {@link MoveProvider} interface
 * with zero changes to {@link GameEngine} or {@link Board}.
 */
public final class MinimaxAIMoveProvider implements MoveProvider {
    private static final int MAX_FEASIBLE_CELLS = 9;

    private final WinChecker winChecker;
    private final MoveProvider fallback = new RandomAIMoveProvider();

    public MinimaxAIMoveProvider(WinChecker winChecker) {
        this.winChecker = winChecker;
    }

    @Override
    public Cell nextMove(Board board, Symbol self) {
        if (board.size() * board.size() > MAX_FEASIBLE_CELLS) {
            return fallback.nextMove(board, self);
        }

        Symbol opponent = self == Symbol.X ? Symbol.O : Symbol.X;
        Cell bestCell = null;
        int bestScore = Integer.MIN_VALUE;

        for (Cell candidate : board.availableCells()) {
            board.place(candidate, self);
            int score = minimax(board, candidate, self, opponent, false, Integer.MIN_VALUE, Integer.MAX_VALUE, 1);
            board.clear(candidate);
            if (score > bestScore) {
                bestScore = score;
                bestCell = candidate;
            }
        }
        return bestCell;
    }

    private int minimax(Board board, Cell lastMove, Symbol self, Symbol opponent,
                        boolean maximizing, int alpha, int beta, int depth) {
        Symbol justMoved = maximizing ? opponent : self;
        if (winChecker.hasWon(board, lastMove, justMoved)) {
            int sign = justMoved == self ? 1 : -1;
            return sign * (10 - depth);
        }
        if (board.isFull()) {
            return 0;
        }

        List<Cell> candidates = board.availableCells();
        if (maximizing) {
            int best = Integer.MIN_VALUE;
            for (Cell c : candidates) {
                board.place(c, self);
                best = Math.max(best, minimax(board, c, self, opponent, false, alpha, beta, depth + 1));
                board.clear(c);
                alpha = Math.max(alpha, best);
                if (beta <= alpha) break;
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (Cell c : candidates) {
                board.place(c, opponent);
                best = Math.min(best, minimax(board, c, self, opponent, true, alpha, beta, depth + 1));
                board.clear(c);
                beta = Math.min(beta, best);
                if (beta <= alpha) break;
            }
            return best;
        }
    }
}
