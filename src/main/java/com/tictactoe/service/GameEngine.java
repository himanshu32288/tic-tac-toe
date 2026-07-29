package com.tictactoe.service;

import com.tictactoe.entity.Move;
import com.tictactoe.entity.Player;
import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.GameStatus;
import com.tictactoe.enums.Symbol;
import com.tictactoe.observer.GameObserver;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Orchestrates turns, delegates move retrieval to each {@link Player}'s
 * {@link MoveProvider}, tracks {@link Move} history for undo, and notifies
 * subscribed {@link GameObserver}s.
 */
public final class GameEngine {
    private final Board board;
    private final WinChecker winChecker;
    private final Deque<Player> turnOrder;
    private final Deque<Move> history = new ArrayDeque<>();
    private final List<GameObserver> observers = new ArrayList<>();
    private GameStatus status = GameStatus.IN_PROGRESS;
    private Symbol winner;

    public GameEngine(int boardSize, int winLength, List<Player> players) {
        this.board = new Board(boardSize);
        this.winChecker = new WinChecker(winLength);
        this.turnOrder = new ArrayDeque<>(players);
    }

    public void subscribe(GameObserver observer) {
        observers.add(observer);
    }

    public GameStatus status() {
        return status;
    }

    public Board board() {
        return board;
    }

    public void play() {
        while (status == GameStatus.IN_PROGRESS) {
            playTurn();
        }
    }

    /** Advances exactly one turn; useful for step-by-step / testable control. */
    public void playTurn() {
        if (status != GameStatus.IN_PROGRESS) {
            return;
        }
        Player current = turnOrder.peekFirst();
        Cell cell = current.nextMove(board);
        board.place(cell, current.symbol());

        Move move = new Move(cell, current.symbol());
        history.push(move);
        observers.forEach(o -> o.onMove(move));
        board.print();

        if (winChecker.hasWon(board, cell, current.symbol())) {
            status = GameStatus.WON;
            winner = current.symbol();
            observers.forEach(o -> o.onGameOver(status, winner));
        } else if (board.isFull()) {
            status = GameStatus.DRAW;
            observers.forEach(o -> o.onGameOver(status, null));
        } else {
           turnOrder.addLast(turnOrder.pollFirst());
        }
    }

    /** Reverts the last move, restoring turn order and IN_PROGRESS status. */
    public void undo() {
        if (history.isEmpty()) {
            return;
        }
        Move last = history.pop();
        board.clear(last.cell());
        turnOrder.addFirst(turnOrder.pollLast());
        status = GameStatus.IN_PROGRESS;
        winner = null;
    }
}
