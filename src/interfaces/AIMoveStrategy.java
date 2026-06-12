package interfaces;

import components.Board;

public class AIMoveStrategy implements MoveStrategy{
    @Override
    public Move nextMove(Board board) {
        int i = 0, j = 0, n = board.getSize();
        while (i<n) {
            while (j<n) {
                if (board.isEmpty(i, j)) {
                    return new Move(i,j);
                }
                j++;
            }
            i++; j=0;
        }
        return new Move(-1,-1);
    }
}