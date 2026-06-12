package components;

import enums.PlayerSymbol;

public class Cell{
    PlayerSymbol symbol;

    public Cell() {
        this.symbol = null;
    }

    public boolean isEmpty() {
        return symbol == null;
    } 

    public void setSymbol(PlayerSymbol playerSymbol) {
        this.symbol = playerSymbol;
    }

    public PlayerSymbol getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return symbol == null ? "_" : symbol.toString();
    }
}