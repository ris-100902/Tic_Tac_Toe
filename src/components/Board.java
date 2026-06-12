package components;

import enums.PlayerSymbol;

public class Board{
    int size;
    Cell[][]grid;
    StringBuilder boardPrint;

    Board(int size) {
        this.size = size;
        grid = new Cell[size][size];
        for (int i = 0;i<size;i++) {
            for (int j=0;j<size;j++) {
                grid[i][j] = new Cell();    
            }
        }
        IO.println("Board Created");
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(int i,int j) {
        return grid[i][j].getSymbol() == null;
    }

    boolean placeSymbol(int r, int c, PlayerSymbol symbol) {
        if (r<0 || c<0 || r>=size || c>=size) {
            return false;
        }
        if (!grid[r][c].isEmpty()) return false;

        grid[r][c].setSymbol(symbol);
        return true;
    }

    boolean checkWin(int r, int c, PlayerSymbol symbol) {
        int i = r-1, sum = 1;
        while (i>=0 && grid[i][c].getSymbol() == symbol) {sum++; i--;}
        i = r+1;
        while (i<size && grid[i][c].getSymbol() == symbol) {sum++; i++;}
        if (sum == size) return true;

        /////////////////
        int j = c-1; sum = 1;
        while (j>=0 && grid[r][j].getSymbol() == symbol) {sum++; j--;}
        j = c+1;
        while (j<size && grid[r][j].getSymbol() == symbol) {sum++; j++;}
        if (sum == size) return true;

        //////////////////
        if (r==c) {
            int a = 0, sumDiag = 0;
            while (a<size && grid[a][a].getSymbol() == symbol) {a++; sumDiag++;}
            if (sumDiag == size) return true;
        }

        if (r+c == size - 1) {
            int a = 0, sumDiag = 0;
            while (a<size && grid[a][size-a-1].getSymbol() == symbol) {a++; sumDiag++;}
            if (sumDiag == size) return true;
        }
        return false;
    }

    
    public String printBoard() {
        boardPrint = new StringBuilder();
        for (int i=0;i<size;i++) {
            StringBuilder row = new StringBuilder();
            if (i>0) row.append("        ");
            for (int j=0;j<size;j++) {
                row.append(grid[i][j]).append(" ");
            }
            boardPrint.append(row.append("\n").toString());
        }
        return boardPrint.toString();
    }

    boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j=0;j<size;j++) {
                if (grid[i][j].isEmpty()) return false;
            }   
        }
        return true;
    } 
}