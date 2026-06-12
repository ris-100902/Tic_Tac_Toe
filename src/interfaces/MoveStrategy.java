package interfaces;

import components.Board;

public interface MoveStrategy {
    Move nextMove(Board board) throws InterruptedException;
}