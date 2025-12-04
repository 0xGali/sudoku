package com.miage.sudoku;

public class Colonne {
    private int numColonne;
    private Case[] cases;

    public Colonne(int numLigne, Case[] cases) {
        this.numColonne = numLigne;
        this.cases = cases;
    }
}
