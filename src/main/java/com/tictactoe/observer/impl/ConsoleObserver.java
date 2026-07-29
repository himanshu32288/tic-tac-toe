package com.tictactoe.observer.impl;

import com.tictactoe.enums.GameStatus;
import com.tictactoe.entity.Move;
import com.tictactoe.enums.Symbol;
import com.tictactoe.observer.GameObserver;

public final class ConsoleObserver implements GameObserver {
    @Override
    public void onMove(Move move) {
        System.out.println(move.symbol() + " -> " + move.cell());
    }

    @Override
    public void onGameOver(GameStatus status, Symbol winner) {
        if (status == GameStatus.DRAW) {
            System.out.println("Game over: Draw!");
        } else {
            System.out.println("Game over: " + winner + " wins!");
        }
    }
}
