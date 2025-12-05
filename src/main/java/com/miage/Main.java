package com.miage;

import com.miage.algorithme.AlgorithmeGenetique;
import com.miage.sudoku.Grille;

public class Main {
    public static void main(String[] args) {
        String str = "000090005000002070245000000008027000709000402000160800000000519390800000600070000";
        Grille g = new Grille(str);
        AlgorithmeGenetique ag = new AlgorithmeGenetique(g,10);
        ag.remplirLesGrilles();
        System.out.println(ag.grillesEtScores());
    }
}