package com.systemdesign;

import com.systemdesign.service.BoardGame;
import com.systemdesign.service.TicTacToe;
import com.systemdesign.strategy.concreteStrategy.ComputerStrategy;
import com.systemdesign.strategy.concreteStrategy.HumanStrategy;

public class Main {
    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        BoardGame ticTacToe = new TicTacToe(row, col, new HumanStrategy("Alice"), new ComputerStrategy());
        ticTacToe.startGame();
    }
}
