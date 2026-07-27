package com.tictactoe;

public final class Main {
    public static void main(String[] args) {
        int boardSize = 3;
        int winLength = 3;

        Player playerX = new Player(Symbol.X, new HumanMoveProvider());
        Player playerO = new Player(Symbol.O, new RandomAIMoveProvider());

        GameEngine engine = new GameEngine(boardSize, winLength, playerX, playerO);
        engine.subscribe(new ConsoleObserver());
        engine.play();

        engine.board().print();
    }
}
