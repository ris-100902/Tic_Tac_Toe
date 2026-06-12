package components;

import enums.PlayerSymbol;
import interfaces.MoveStrategy;

public class Player{
    private final String name;
    private final PlayerSymbol symbol;
    private final MoveStrategy moveStrategy;

    public Player(String name, PlayerSymbol symbol, MoveStrategy moveStrategy) {
        this.name = name;
        this.symbol = symbol;
        this.moveStrategy = moveStrategy;
    }

    public String getName () {
        return name;
    }

    public PlayerSymbol getSymbol() {
        return symbol;
    }

    public MoveStrategy getMoveStrategy(){
        return moveStrategy;
    }

    @Override
    public String toString(){
        return this.name;
    }
}