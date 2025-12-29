package com.systemdesign.strategy;

import com.systemdesign.entity.Board;
import com.systemdesign.entity.Position;

public interface PlayerStrategy {
    Position makeMove(Board board);
}
