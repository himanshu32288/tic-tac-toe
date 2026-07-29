package com.tictactoe.service.impl;

import com.tictactoe.entity.Board;
import com.tictactoe.entity.Cell;
import com.tictactoe.enums.Symbol;
import com.tictactoe.service.MoveProvider;

import java.util.List;

public final class RandomAIMoveProvider implements MoveProvider {
    @Override
    public Cell nextMove(Board board, Symbol self) {
        List<Cell> available = board.availableCells();
        int random = (int) (Math.random() * 10) % available.size();
        return available.get(random);
    }
}
