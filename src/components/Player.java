package components;

import enums.PlayerSymbol;
import interfaces.MoveStrategy;

public class Player{
    private final String name;
    private final PlayerSymbol symbol;
    private MoveStrategy moveStrategy;

    public Player(String name, PlayerSymbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName () {
        return name;
    }

    public PlayerSymbol getSymbol() {
        return symbol;
    }

    public void setMoveStrategy(MoveStrategy mvStrategy) {
        this.moveStrategy = mvStrategy;
    }

    public MoveStrategy getMoveStrategy(){
        return moveStrategy;
    }

    @Override
    public String toString(){
        return this.name;
    }
}