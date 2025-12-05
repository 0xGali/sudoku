package com.miage.sudoku;

import java.util.Random;

public class Case {

    private int valeur;
    private Boolean fixe;

    public Case(int valeur, Boolean fixe) {
        if (valeur < 0 || valeur > 9) {
            throw new IllegalArgumentException("valeur out of range");
        }
        this.valeur = valeur;
        this.fixe = fixe;
    }

    public void setValeur(int valeur) {
        if(!fixe) {
            if (valeur < 0 || valeur > 9) {
                throw new IllegalArgumentException("valeur out of range");
            }
            this.valeur = valeur;
        }
    }

    public String toString(){
        if(valeur != 0){
            return "|"+String.valueOf(valeur)+"|";
        }
        return "| |";
    }

    public void randomize(){
        if(!fixe){
            Random r = new Random();
            valeur = r.nextInt(9)+1;
        }
    }
}
