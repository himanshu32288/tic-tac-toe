package com.tictactoe.observer;

import com.tictactoe.enums.GameStatus;
import com.tictactoe.entity.Move;
import com.tictactoe.enums.Symbol;

/**
 * Observer: lets UI/console/logging/scoreboard subscribe to game events
 * without GameEngine knowing anything about presentation (Open/Closed).
 */
public interface GameObserver {
    void onMove(Move move);

    void onGameOver(GameStatus status, Symbol winner);
}
