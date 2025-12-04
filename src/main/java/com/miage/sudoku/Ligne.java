package com.miage.sudoku;

public class Ligne {

    private int numLigne;
    private Case[] cases;

    public Ligne(int numLigne, Case[] cases) {
        this.numLigne = numLigne;
        this.cases = cases;
    }

    public String toString(){
        StringBuilder s = new StringBuilder();
        for(int i = 0; i < 9; i++){
            s.append(cases[i].toString());
        }
        return s.toString();
    }
}
