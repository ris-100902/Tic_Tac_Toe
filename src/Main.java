import components.Game;
import components.Player;
import enums.GameState;
import enums.PlayerSymbol;
import interfaces.AIMoveStrategy;
import interfaces.HumanMoveStrategy;
import interfaces.Move;
import logger.Logger;

class Main{
    public static void main(String[]args) throws InterruptedException{
        
        Player p1 = new Player("A", PlayerSymbol.O, new HumanMoveStrategy());
        Player p2 = new Player("B", PlayerSymbol.X, new AIMoveStrategy());
        Game game = new Game.GameBuilder().setPlayer1(p1).setPlayer2(p2).setSize(3).build();
    
        game.createBoard();
        IO.println("Game initialized");
    
        Logger.getInstance();
        LoggerThread loggerThread = new LoggerThread();
        loggerThread.start();
    
        while (game.getGameState()==GameState.IN_PROGRESS) {
            Player curr = game.getCurrentPlayer();
            Move mv = curr.getMoveStrategy().nextMove(game.getBoard());
            boolean moved = game.makeMove(curr, mv.getR(), mv.getC());
            if (!moved) {
                Logger.getInstance().logMove("Illegal move, try again");
            } else {
                Logger.getInstance().logMove("Player : " + curr + " Moved at " + mv.getR()+"," + mv.getC());
                Logger.getInstance().logMove(game.getBoard().printBoard());
            }
        }
        if (game.getGameState() == GameState.DRAW) {
            Logger.getInstance().logMove("Game Draw");
        } else {
            Logger.getInstance().logMove("Player " + game.getWinner() + " won");
        }
        Logger.getInstance().logMove("Logger Thread stopped");
        loggerThread.join();
    }
}

class LoggerThread extends Thread{
    public void run() {
        String str = "Logger Thread running...";
        IO.println(str);

        while (true){
            try {
                String message = Logger.queue.take();
                if (message.equals("Logger Thread stopped")) {
                    IO.println(message);
                    break;
                }
                IO.println("[LOG] : " + message);
            } catch (InterruptedException ex) {
                System.getLogger(LoggerThread.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}