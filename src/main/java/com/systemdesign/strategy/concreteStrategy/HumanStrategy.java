package com.systemdesign.strategy.concreteStrategy;

import com.systemdesign.entity.Board;
import com.systemdesign.entity.Position;
import com.systemdesign.strategy.PlayerStrategy;

import java.util.Scanner;

public class HumanStrategy implements PlayerStrategy {
    private Scanner scanner;
    private String playerName;

    public HumanStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }
    @Override
    public Position makeMove(Board board) {
        System.out.println("Enter your move (row and column): " + playerName);
        while (true) {
            try {
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                if (board.isValidMove(row, col)) {
                    return new Position(row, col);
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter valid row and column numbers.");
                scanner.nextLine();
            }
        }
    }
}
