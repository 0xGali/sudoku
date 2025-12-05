package com.miage.algorithme;

import com.miage.sudoku.Case;
import com.miage.sudoku.Grille;

import java.util.Random;

public class AlgorithmeGenetique {

    private Grille[] g;
    private static Random rand;

    public AlgorithmeGenetique(Grille g, int nbGrilles) {
        this.g = new Grille[nbGrilles];
        for(int i = 0; i < nbGrilles; i++){
            //obligé de faire ça pour que le random marche
            this.g[i] = new Grille(g.getCases());
        }
        rand = new Random();
    }

    public void remplirLesGrilles(){
        for(int i = 0; i < g.length; i++){
            g[i] = AlgorithmeGenetique.remplirLaGrille(g[i]);
        }
    }

    private static Grille remplirLaGrille(Grille g){
        Case[] cases = g.getCases();
        for(int i = 0; i < cases.length; i++){
            Case c = new Case(rand.nextInt(1,10),false);
            cases[i] = c;
        }
        return new Grille(cases);
    }

    public String grillesEtScores(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < g.length; i++){
            sb.append(g[i]);
            sb.append("\n");
            sb.append("score : "+g[i].calculerScore());
            sb.append("\n");
        }
        return sb.toString();
    }


}
