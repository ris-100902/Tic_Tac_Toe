package components;

import enums.GameState;

public class Game{
    Board board;
    Player player1;
    Player player2;
    Player currPlayer;
    Player winner;
    GameState currState;

    Integer size;

    private Game() {}

    public static class GameBuilder {
        private final Game game = new Game();

        public GameBuilder setSize(int size) {
            game.size = size;
            return this;
        }

        public GameBuilder setPlayer1(Player p1) {
            game.player1 = p1;
            game.currPlayer = p1;
            return this;
        }

        public GameBuilder setPlayer2(Player p2) {
            game.player2 = p2;
            return this;
        }

        public Game build() {
            if (game.player1 == null || game.size == null || game.player2 == null) {
                throw new RuntimeException("Set size & Players");
            }
            game.currState = GameState.IN_PROGRESS;
            return game;
        }
    }

    public void createBoard() {
        this.board = new Board(size);
    }

    public Player getCurrentPlayer() {
        return currPlayer;
    }

    public GameState getGameState() {
        return currState;
    }

    public Player getWinner() {
        return winner;
    }

    public Board getBoard(){
        return board;
    }

    public boolean makeMove(Player p, int r, int c) {
        if (currState!=GameState.IN_PROGRESS || p!=currPlayer) {
            return false;
        }
        if (!board.placeSymbol(r, c, p.getSymbol())) return false;
        if (board.checkWin(r, c, p.getSymbol())) {
            currState = GameState.WON;
            winner = p;
        } else if (board.isFull()) {
            currState = GameState.DRAW;
        } else {
            currPlayer = (currPlayer == player1) ? player2 : player1;
        }
        return true;
    }
}