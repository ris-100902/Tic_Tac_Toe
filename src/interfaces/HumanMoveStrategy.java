package interfaces;

import components.Board;
import logger.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HumanMoveStrategy implements MoveStrategy {
    
    @Override
    public Move nextMove(Board board) throws InterruptedException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            Logger.getInstance().logMove("Input row number : ");
            int row = Integer.parseInt(br.readLine());
            Logger.getInstance().logMove("Input column number : ");
            int column = Integer.parseInt(br.readLine());

            return new Move(row, column);
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Illegal Input", e);
        }
    }
}