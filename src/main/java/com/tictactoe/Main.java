package com.tictactoe;

import com.tictactoe.entity.Player;
import com.tictactoe.enums.Symbol;
import com.tictactoe.observer.impl.ConsoleObserver;
import com.tictactoe.service.GameEngine;
import com.tictactoe.service.impl.HumanMoveProvider;
import com.tictactoe.service.impl.RandomAIMoveProvider;

import java.util.List;

public final class Main {
    public static void main(String[] args) {
        int boardSize = 3;
        int winLength = 3;

        Player playerX = new Player(Symbol.X, new HumanMoveProvider());
        Player playerO = new Player(Symbol.O, new RandomAIMoveProvider());

        GameEngine engine = new GameEngine(boardSize, winLength, List.of(playerX, playerO));
        engine.subscribe(new ConsoleObserver());
        engine.play();

        engine.board().print();
    }
}
