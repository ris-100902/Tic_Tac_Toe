package interfaces;

import components.Board;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import logger.Logger;

public class HumanMoveStrategy implements MoveStrategy {
    
    @Override
    public Move nextMove(Board board) throws InterruptedException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            try {
                Logger.getInstance().logMove("Input row number : ");
                int row = Integer.parseInt(br.readLine());
                Logger.getInstance().logMove("Input column number : ");
                int column = Integer.parseInt(br.readLine());
    
                return new Move(row, column);
            } catch (IOException | NumberFormatException | InterruptedException e) {
                Logger.getInstance().logMove("Illegal Input");
            }
        }
    }
}