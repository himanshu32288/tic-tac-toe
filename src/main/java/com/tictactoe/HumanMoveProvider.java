package com.tictactoe;

import java.util.Scanner;

/** Reads a move from stdin as "row,col". Retries on bad/occupied input. */
public final class HumanMoveProvider implements MoveProvider {
    private final Scanner in;

    public HumanMoveProvider() {
        this(new Scanner(System.in));
    }

    public HumanMoveProvider(Scanner in) {
        this.in = in;
    }

    @Override
    public Cell nextMove(Board board, Symbol self) {
        while (true) {
            System.out.print("Enter row,col for " + self + ": ");
            try {
                String[] parts = in.nextLine().split(",");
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
