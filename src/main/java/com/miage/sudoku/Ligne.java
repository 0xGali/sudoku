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

    public int calculerScore(){
        int score = 0;
        for (int i=1; i<10; i++){
            boolean alreadyFound = false;
            for (int j=0; j<9; j++){
                if(cases[j].getValeur() == i && !alreadyFound){
                    score++;
                    alreadyFound = true;
                }
            }
        }
        return score;
    }
}
