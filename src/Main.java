import components.Game;
import components.Player;
import enums.GameState;
import enums.PlayerSymbol;
import interfaces.AIMoveStrategy;
import interfaces.HumanMoveStrategy;
import interfaces.Move;
import logger.Logger;

class Main{
    public static void main(String[]args) {

        Player p1 = new Player("A", PlayerSymbol.O, new HumanMoveStrategy());
        Player p2 = new Player("B", PlayerSymbol.X, new AIMoveStrategy());
        Game game = new Game.GameBuilder().setPlayer1(p1).setPlayer2(p2).setSize(3).build();

        game.createBoard();
        IO.println("Game initialized");

        while (game.getGameState()==GameState.IN_PROGRESS) {
            Move mv = game.getCurrentPlayer().getMoveStrategy().nextMove(game.getBoard());
            boolean moved = game.makeMove(game.getCurrentPlayer(), mv.getR(), mv.getC());
            if (!moved) {
                IO.println("Illegal move, try again");
            } else {
                Logger.getInstance().logMove("Player : " + game.getCurrentPlayer() + " Moved at " + mv.getR()+"," + mv.getC());
                game.getBoard().printBoard();
            }
        }
    }
}