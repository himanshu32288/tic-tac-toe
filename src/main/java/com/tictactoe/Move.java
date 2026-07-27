package com.tictactoe;

/** A single applied move, used for move history / undo. */
public record Move(Cell cell, Symbol symbol) {
}
