package multithreading;

import components.Game;
import components.Player;
import enums.GameState;
import enums.PlayerSymbol;
import interfaces.Move;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import logger.Logger;

public class GameServer{
    private static final int PORT = 8080;
    private static final int THREAD_POOL_SIZE = 2;
    private final Object turnLock = new Object();

    private static Game game;
    private static ConcurrentHashMap<String, PrintWriter>activeClients;

    public static void main(String[] args)  throws InterruptedException, IOException{
        
        Player p1 = new Player("A", PlayerSymbol.O);
        Player p2 = new Player("B", PlayerSymbol.X);
        game = new Game.GameBuilder().setPlayer1(p1).setPlayer2(p2).setSize(3).build();
    
        game.createBoard();
        IO.println("Game initialized");
    
        Logger.getInstance();
        LoggerThread loggerThread = new LoggerThread();
        loggerThread.start();

        ExecutorService threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        activeClients = new ConcurrentHashMap<>();
        
        GameServer gameServer = new GameServer();
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            IO.println("Server listening on PORT : " + PORT);
            Socket s1 = serverSocket.accept();
            Socket s2 = serverSocket.accept();
            
            ClientHandler c1 = new ClientHandler(s1, gameServer, p1);
            ClientHandler c2 = new ClientHandler(s2, gameServer, p2);

            activeClients.put("client1", c1.getWriter());
            activeClients.put("client2", c2.getWriter());

            threadPool.submit(c1);
            threadPool.submit(c2);
            
        } finally{
            threadPool.shutdown();
            threadPool.awaitTermination(1000, TimeUnit.SECONDS);
        }
        
        if (game.getGameState() == GameState.DRAW) {
            Logger.getInstance().logMove("Game Draw");
        } else {
            Logger.getInstance().logMove("Player " + game.getWinner() + " won");
        }
        Logger.getInstance().logMove("Logger Thread stopped");
        loggerThread.join();
    }

    public void processMove(ClientHandler client, String input) throws InterruptedException, NumberFormatException{
        synchronized (turnLock) {
            
            Player curr = client.getPlayer();
            String[]move = input.trim().split(" ");
            if (move.length != 2) {
                throw new RuntimeException("Illegl input");
            }
            Move mv = new Move(Integer.parseInt(move[0]), Integer.parseInt(move[1]));
            boolean moved = game.makeMove(curr, mv.getR(), mv.getC());
            if (!moved) {
                Logger.getInstance().logMove("Illegal move, try again");
            } else {
                Logger.getInstance().logMove("Player : " + curr + " Moved at " + mv.getR()+"," + mv.getC());
                Logger.getInstance().logMove(game.getBoard().printBoard());
            }

            turnLock.notifyAll();
        }
    }

    public Game getGame(){
        return game;
    }

    public void broadcast(String message) {
        for (PrintWriter writer: activeClients.values()) {
            try {
                writer.println(message);
                writer.flush();
            } catch (Exception e) {
                IO.println(e.getMessage());
            }
        }
    }

    public Object getLock() {
        return turnLock;
    }
}

class ClientHandler implements Runnable {
    private final Socket socket;
    private final GameServer gameServer;
    private final Player player;
    private final PrintWriter out;
    
    public ClientHandler(Socket socket, GameServer gameServer, Player player) throws IOException {
        this.socket = socket;
        this.gameServer = gameServer;
        this.player = player;
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void run() {
        try (
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ){
            String inputLine;
            out.println("You are player : " + player.getName());
            out.println("You symbol is : " + player.getSymbol());
            out.println("[LOG] : " + gameServer.getGame().getBoard().printBoard());

            while (gameServer.getGame().getGameState() == GameState.IN_PROGRESS) {
                synchronized (gameServer.getLock()) {
                    while (player != gameServer.getGame().getCurrentPlayer()) {
                        out.println("Waiting for opponent to move");
                        try { gameServer.getLock().wait();} catch (InterruptedException e) {}
                    }
                }
                out.println("Your Move");
                inputLine = br.readLine();
                IO.println("Input from client: " + inputLine);
                if ("--SHUTDOWN--".equalsIgnoreCase(inputLine)) break;
                else {
                    try {gameServer.processMove(this, inputLine);} catch (InterruptedException e) {}
                }
                gameServer.broadcast("[LOG] : " + gameServer.getGame().getBoard().printBoard());
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } finally {
            try {socket.close();} catch (IOException e) {}
        }
    }

    public Player getPlayer() {
        return this.player;
    }

    public PrintWriter getWriter() {
        return this.out;
    }
}

class LoggerThread extends Thread{
    @Override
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