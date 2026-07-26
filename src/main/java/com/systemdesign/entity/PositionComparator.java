package com.systemdesign.entity;

import java.util.Comparator;

public class PositionComparator implements Comparator<Position> {
    @Override
    public int compare(Position o1, Position o2) {
        return o1.getRow() != o2.getRow() ? o1.getRow() - o2.getRow() : o1.getCol() - o2.getCol();
    }
}
