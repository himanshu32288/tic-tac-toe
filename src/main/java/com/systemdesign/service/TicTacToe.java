package com.systemdesign.service;

import com.systemdesign.entity.Board;
import com.systemdesign.entity.Player;
import com.systemdesign.entity.Position;
import com.systemdesign.enums.GameState;
import com.systemdesign.enums.Symbol;
import com.systemdesign.strategy.PlayerStrategy;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TicTacToe implements BoardGame {
    private final Board board;
    private final Queue<Player> players;
    private GameState gameState;
    private Symbol winnerSymbol;


    public TicTacToe(int row, int col, PlayerStrategy xStrategy, PlayerStrategy oStrategy) {
        this.board = new Board(row, col);
        this.players = new LinkedList<>(List.of(new Player(Symbol.X, xStrategy), new Player(Symbol.O, oStrategy)));
        this.gameState = GameState.IN_PROGRESS;
    }

    @Override
    public void startGame() {
        while (gameState == GameState.IN_PROGRESS) {
            Player currentPlayer = players.peek();
            board.printBoard();
            System.out.println("Current player: " + currentPlayer);

            Position position = currentPlayer.makeMove(board);
            board.placeSymbol(position, currentPlayer.getSymbol());

            updateGameState(currentPlayer);

            if (gameState == GameState.IN_PROGRESS) {
                players.add(players.poll());
            }
        }
        announceResult();
    }

    private void updateGameState(Player currentPlayer) {
        if (isWin(currentPlayer.getSymbol())) {
            gameState = GameState.Win;
            winnerSymbol = currentPlayer.getSymbol();
        } else if (board.isFull()) {
            gameState = GameState.DRAW;
        }
    }

    private boolean isWin(Symbol symbol) {
        return board.checkWin(symbol);
    }


    private void announceResult() {
        board.printBoard();
        if (gameState == GameState.DRAW) {
            System.out.println("The game is a draw!");
        } else {
            System.out.println("Player with symbol " + winnerSymbol + " wins!");
        }
    }
}
