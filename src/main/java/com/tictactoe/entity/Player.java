package com.tictactoe.entity;

import com.tictactoe.enums.Symbol;
import com.tictactoe.service.MoveProvider;

/** Binds a symbol to its move-generation strategy. */
public final class Player {
    private final Symbol symbol;
    private final MoveProvider moveProvider;

    public Player(Symbol symbol, MoveProvider moveProvider) {
        this.symbol = symbol;
        this.moveProvider = moveProvider;
    }

    public Symbol symbol() {
        return symbol;
    }

    public Cell nextMove(Board board) {
        return moveProvider.nextMove(board, symbol);
    }

    @Override
    public String toString() {
        return "Player{" + symbol + '}';
    }
}
