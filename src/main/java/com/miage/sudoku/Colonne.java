package com.miage.sudoku;

public class Colonne {
    private int numColonne;
    private Case[] cases;

    public Colonne(int numLigne, Case[] cases) {
        this.numColonne = numLigne;
        this.cases = cases;
    }

    public String toString(){
        StringBuilder s = new StringBuilder();
        for(int i = 0; i < 9; i++){
            s.append(cases[i].toString());
            s.append("\n");
        }
        return s.toString();
    }
}
