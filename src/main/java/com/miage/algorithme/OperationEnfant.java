package com.miage.algorithme;

import com.miage.sudoku.Case;
import com.miage.sudoku.Grille;

public class OperationEnfant {

    public static Grille reproduction(Grille[] couple, int debut, int fin){
        Case[] chromosomes = new Case[81];
        for (int i = 0; i < chromosomes.length; i++) {
            chromosomes[i] = couple[0].getCases()[i];
            if(i>debut && i<fin){
                chromosomes[i] = couple[1].getCases()[i];
            }
        }
        return new Grille(chromosomes);
    }

    public static Grille mutation(Grille grille, int indiceChromosome, int valeur){
        Case[] chromosomes = grille.getCases();
        Grille enfant = new Grille(chromosomes);
        enfant.getCases()[indiceChromosome].setValeur(valeur);
        return enfant;
    }

}
