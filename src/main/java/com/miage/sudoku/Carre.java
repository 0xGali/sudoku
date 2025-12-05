package com.miage.sudoku;

public class Carre {
    private int numCarre;
    private Case[] cases;

    public Carre(int numCarre, Case[] cases) {
        this.numCarre = numCarre;
        this.cases = cases;
    }

    public String toString(){
        StringBuilder s = new StringBuilder();
        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                s.append(cases[3*i+j].toString());
            }
            s.append("\n");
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
