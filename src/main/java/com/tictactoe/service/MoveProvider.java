package com.tictactoe.service;

import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.Symbol;

/**
 * Strategy interface: decides the next move given the current board state.
 * Enables plugging in Human input, random AI, or a future Minimax/alpha-beta
 * AI without any change to {@link GameEngine}.
 */
public interface MoveProvider {
    Cell nextMove(Board board, Symbol self);
}
