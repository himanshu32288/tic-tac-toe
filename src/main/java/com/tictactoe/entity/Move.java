package com.tictactoe.entity;

import com.tictactoe.enums.Symbol;

/** A single applied move, used for move history / undo. */
public record Move(Cell cell, Symbol symbol) {
}
