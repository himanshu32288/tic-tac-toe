package com.tictactoe.service;

import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.Symbol;

/**
 * Isolated win-detection, decoupled from {@link Board} storage so board
 * size and win-length (e.g. 5-in-a-row on a 15x15 gomoku board) can vary
 * independently of each other.
 *
 * Checks only the 4 lines through the last-placed cell (row, col, diagonal,
 * anti-diagonal) rather than scanning the whole board -> O(winLength) per
 * move instead of O(size^2).
 */
public final class WinChecker {
    private final int winLength;

    public WinChecker(int winLength) {
        this.winLength = winLength;
    }

    public boolean hasWon(Board board, Cell last, Symbol symbol) {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int[] d : directions) {
            int count = 1;
            count += countInDirection(board, last, symbol, d[0], d[1]);
            count += countInDirection(board, last, symbol, -d[0], -d[1]);
            if (count >= winLength) {
                return true;
            }
        }
        return false;
    }

    private int countInDirection(Board board, Cell start, Symbol symbol, int dRow, int dCol) {
        int count = 0;
        int r = start.row() + dRow;
        int c = start.col() + dCol;
        Cell cursor = new Cell(r, c);
        while (board.isInBounds(cursor) && board.at(cursor) == symbol) {
            count++;
            r += dRow;
            c += dCol;
            cursor = new Cell(r, c);
        }
        return count;
    }
}
