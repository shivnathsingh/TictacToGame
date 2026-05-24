package models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int boardSize;
    private List<List<Cell>> board;

    // constructor just initilize with empty cells

    public  Board(int boardSize)
    {
        this.boardSize=boardSize;
        board=new ArrayList<>();

        for(int i=0;i<boardSize;i++)
        {
            board.add(new ArrayList<>());
            for(int j=0;j<boardSize;j++)
            {
               board.get(i).add(new Cell(i,j));
            }
        }
    }


    public int getBoardSize() {
        return boardSize;
    }

    public void setBoardSize(int boardSize) {
        this.boardSize = boardSize;
    }

    public List<List<Cell>> getBoard() {
        return board;
    }

    public void setBoard(List<List<Cell>> board) {
        this.board = board;
    }
}
