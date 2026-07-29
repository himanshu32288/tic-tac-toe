package com.tictactoe.entity;

import com.tictactoe.enums.Symbol;
import com.tictactoe.service.WinChecker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Owns the board state and pure board mutations.
 * Win-detection logic lives in {@link WinChecker}, deliberately kept out
 * of this class so board size and win-length can vary independently.
 */
public final class Board {
    private final int size;
    private final Symbol[][] grid;

    public Board(int size) {
        this.size = size;
        this.grid = new Symbol[size][size];
        for (Symbol[] row : grid) {
            Arrays.fill(row, Symbol.EMPTY);
        }
    }

    public int size() {
        return size;
    }

    public Symbol at(Cell c) {
        return grid[c.row()][c.col()];
    }

    public boolean isEmpty(Cell c) {
        return at(c) == Symbol.EMPTY;
    }

    public boolean isInBounds(Cell c) {
        return c.row() >= 0 && c.row() < size && c.col() >= 0 && c.col() < size;
    }

    public void place(Cell c, Symbol s) {
        if (!isEmpty(c)) {
            throw new IllegalStateException("Cell occupied: " + c);
        }
        grid[c.row()][c.col()] = s;
    }

    public void clear(Cell c) {
        grid[c.row()][c.col()] = Symbol.EMPTY;
    }

    public boolean isFull() {
        return Arrays.stream(grid).flatMap(Arrays::stream).noneMatch(s -> s == Symbol.EMPTY);
    }

    public List<Cell> availableCells() {
        List<Cell> cells = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == Symbol.EMPTY) {
                    cells.add(new Cell(r, c));
                }
            }
        }
        return cells;
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Symbol s = grid[r][c];
                sb.append(s == Symbol.EMPTY ? "_" : s).append(' ');
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
