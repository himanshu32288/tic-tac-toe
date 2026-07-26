package com.systemdesign.entity;


import com.systemdesign.enums.Symbol;

import java.util.ArrayList;
import java.util.List;

public class Board {
    int row, col;
    Symbol[][] boardMatrix;

    public Board(int row, int col) {
        this.row = row;
        this.col = col;
        boardMatrix = new Symbol[row][col];
    }
    
    public void placeSymbol(Position position, Symbol symbol) {
        if (boardMatrix == null) {
            boardMatrix = new Symbol[row][col];
        }
        boardMatrix[position.getRow()][position.getCol()] = symbol;
    }

    public boolean isValidMove(int row, int col) {
        return boardMatrix[row][col] == null;
    }

    public List<Position> getAvailablePositions() {
        List<Position> available = new ArrayList<>();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (boardMatrix[i][j] == null) {
                    available.add(new Position(i, j));
                }
            }
        }
        return available;
    }
    
    public void printBoard() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (boardMatrix[i][j] != null) {
                    System.out.print(boardMatrix[i][j] + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }

    public boolean isFull() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (boardMatrix[i][j] == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkWin(Symbol symbol) {
        for (int i = 0; i < row; i++) {
            boolean rowWin = true;
            for (int j = 0; j < col; j++) {
                if (boardMatrix[i][j] != symbol) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }
        for (int j = 0; j < col; j++) {
            boolean colWin = true;
            for (int i = 0; i < row; i++) {
                if (boardMatrix[i][j] != symbol) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }
        // Check main diagonal
        boolean mainDiagWin = true;
        for (int i = 0; i < row; i++) {
            if (boardMatrix[i][i] != symbol) {
                mainDiagWin = false;
                break;
            }
        }
        if (mainDiagWin) return true;

        boolean antiDiagWin = true;
        for (int i = 0; i < row; i++) {
            if (boardMatrix[i][col - 1 - i] != symbol) {
                antiDiagWin = false;
                break;
            }
        }
        return antiDiagWin;
    }
}
