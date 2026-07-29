package com.tictactoe.service.impl;

import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.Symbol;
import com.tictactoe.service.MoveProvider;

import java.util.Scanner;

/** Reads a move from stdin as "row,col". Retries on bad/occupied input. */
public final class HumanMoveProvider implements MoveProvider {
    private final Scanner scanner;
    public HumanMoveProvider() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Cell nextMove(Board board, Symbol self) {
        while (true) {
            System.out.print("Enter row,col for " + self + ": ");
            try {
                String[] parts = scanner.nextLine().split(",");
                Cell c = new Cell(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()));
                if (board.isInBounds(c) && board.isEmpty(c)) {
                    return c;
                }
                System.out.println("Invalid or occupied cell, try again.");
            } catch (Exception e) {
                System.out.println("Invalid input format, expected 'row,col'. Try again.");
            }
        }
    }
}
