package com.miage.algorithme;

import com.miage.sudoku.Case;
import com.miage.sudoku.Grille;

import java.util.Arrays;
import java.util.Random;

public class AlgorithmeGenetique {

    private Grille[] g;
    private int nb_gen;
    private static Random rand;

    public AlgorithmeGenetique(Grille g, int nbGrilles) {
        this.g = new Grille[nbGrilles];
        for(int i = 0; i < nbGrilles; i++){
            //obligé de faire ça pour que le random marche
            this.g[i] = new Grille(g.getCases());
        }
        rand = new Random();
        nb_gen = 0;
        remplirLesGrilles();
    }

    private void remplirLesGrilles(){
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

    public void generation(){
        //Affichage generation actuelle
        System.out.println("Génération "+nb_gen+" : ");
        System.out.println(grillesEtScores());
        System.out.println("score de la génération : " + scoreTotal());
        //selection des parents
        Grille[] parents = selectionDesParents();
        for(int j = 0; j < parents.length; j++){
            System.out.println("Parent "+(j+1)+"\n"+parents[j]+parents[j].calculerScore()+"\n");
        }
        //choix des couples
        Grille[][] couples = new Grille[parents.length][2];
        for (int j = 0; j< parents.length;j++){
            couples[j] = new Grille[2];
            couples[j][0] = parents[j];
            couples[j][1] = parents[rand.nextInt(parents.length)];
            System.out.println(couples[j][0]+"\n"+couples[j][1]);
        }
        //generation des enfants
        Grille[] enfants = new Grille[couples.length];
        for(int j = 0; j < couples.length; j++){
            int bordure1 = rand.nextInt(0,81);
            int bordure2 = rand.nextInt(0,81);
            Grille enfant = OperationEnfant.reproduction(couples[j], Math.min(bordure1, bordure2),Math.max(bordure1, bordure2));
            //on effectue un nombre aléatoire de mutation (entre 0 et 5)
            int nb_mutation = rand.nextInt(0,5);
            for(int i = 0; i < nb_mutation; i++){
                OperationEnfant.mutation(enfant,rand.nextInt(0,81),rand.nextInt(1,10));
            }
            enfants[j] = enfant;
        }
        this.g = new Grille[enfants.length];
        for(int i = 0; i < enfants.length; i++){
            //obligé de faire ça pour que le random marche
            this.g[i] = new Grille(enfants[i].getCases());
        }
        nb_gen++;
        //Affichage nouvelle generation
        System.out.println("Génération "+nb_gen+" : ");
        System.out.println(grillesEtScores());
        System.out.println("score de la génération : " + scoreTotal());
    }

    private Grille[] selectionDesParents() {
        Grille[] parents = new Grille[g.length];
        Grille[] classement = classement();
        for (int i = 0; i < g.length / 2; i++) {
            parents[i] = new Grille(classement[i].getCases());
            parents[i + g.length/2] = new Grille(classement[i].getCases());
        }
        if (g.length % 2 == 1) {
            parents[g.length - 1] = new Grille(classement[0].getCases());
        }
        return parents;
    }

        private Grille[] classement(){
        // Copie des grilles
        Grille[] classement = Arrays.copyOf(g, g.length);
        // Trie par ordre décroissant de score
        Arrays.sort(classement, (g1, g2) -> Integer.compare(g2.calculerScore(), g1.calculerScore()));
        return classement;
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

    public int scoreTotal(){
        int score = 0;
        for(int j = 0; j < g.length; j++){
            score += g[j].calculerScore();
        }
        return score;
    }


}
