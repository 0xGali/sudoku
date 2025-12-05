package com.miage.sudoku;

public class Grille {

    private Ligne[] lignes;
    private Colonne[] colonnes;
    private Carre[] carres;
    private Case[] cases;

    public Grille(String str){
        cases = stringToCase(str);
        new Grille(cases);
    }

    public Grille(Case[] cases){
        this.cases = new Case[cases.length];
        for(int i = 0; i < cases.length; i++){
            this.cases[i] = new Case(cases[i].getValeur(),cases[i].getFixe());
        }
        lignes = genererLignes(cases);
        colonnes = genererColonne(cases);
        carres = genererCarres(cases);
    }

    private Ligne[] genererLignes(Case[] cases){
        Ligne[] lignes = new Ligne[9];
        for (int i = 0; i < 9; i++) {
            Case[] case_ligne = new Case[9];
            for (int j = 0; j < 9; j++) {
                case_ligne[j] = cases[i*9+j];
            }
            Ligne ligne = new Ligne(i,case_ligne);
            lignes[i] = ligne;
        }
        return lignes;
    }

    private Colonne[] genererColonne(Case[] cases){
        Colonne[] colonnes = new Colonne[9];
        for (int i = 0; i < 9; i++) {
            Case[] case_colonne = new Case[9];
            for (int j = 0; j < 9; j++) {
                case_colonne[j] = cases[j*9+i];
            }
            Colonne colonne = new Colonne(i,case_colonne);
            colonnes[i] = colonne;
        }
        return colonnes;
    }

    private Carre[] genererCarres(Case[] cases){
        Carre[] carres = new Carre[9];
        for (int i = 0; i < 9; i++) {
            Case[] case_carre = new Case[9];
            for (int j = 0; j < 3; j++) {
                for(int k = 0; k < 3; k++){
                    case_carre[3*j+k] = cases[27*(i/3)+3*(i%3)+j*9+k];
                }
            }
            carres[i] = new Carre(i,case_carre);
        }
        return carres;
    }

    private static Case[] stringToCase(String str){
        Case[] cases = new Case[81];
        for(int i=0; i<cases.length; i++){
            if(str.charAt(i)=='0'){
                cases[i] = new Case(0,false);
            }
            else{
                cases[i] = new Case(Integer.parseInt(Character.toString(str.charAt(i))),true);
            }
        }
        return cases;
    }

    public Case[] getCases(){
        return cases;
    }

    public String toString(){
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            s.append(lignes[i].toString());
            s.append("\n");
        }
        return s.toString();
    }

    public int calculerScore(){
        int score = 0;
        for (int i = 0; i < 9; i++) {
            score += lignes[i].calculerScore()+colonnes[i].calculerScore()+carres[i].calculerScore();
        }
        return score;
    }

    //DEBUG
    //test carres et colonnes
    public String afficherCarres(){
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            s.append(carres[i].toString());
            s.append("\n");
        }
        return s.toString();
    }

    public String afficherColonnes(){
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            s.append(colonnes[i].toString());
            s.append("\n");
        }
        return s.toString();
    }
}
