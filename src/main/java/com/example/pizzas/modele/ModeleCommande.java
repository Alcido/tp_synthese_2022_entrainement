package com.example.pizzas.modele;

import com.example.pizzas.decorateur.*;
import com.example.pizzas.vues.Observateur;
import com.example.pizzas.pizza.*;
import com.example.pizzas.strategy.StrategyFidelite;

import java.util.ArrayList;

public class ModeleCommande implements Sujet{

    private int nbPizza;
    private ArrayList<Pizza> listPizza;
    private int numPizzaCourante;
    private double prixCommande;
    private ArrayList<Observateur> observateurs;
    private double taux;

    public ModeleCommande() {
        nbPizza = 0;
        listPizza = new ArrayList<>();
        observateurs = new ArrayList<>();
        prixCommande = 0;
        numPizzaCourante = -1;
        taux = 1;
    }

    public void enregistrerObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void supprimerObservateur(Observateur o) {

    }

    @Override
    public void notifierObservateur() {
        for (Observateur o : observateurs) {
            o.actualiser(this);
        }
    }

    public void ajouterPizza(String naturePizz) {
        if (nbPizza < 4) {
            Pizza p;
            switch (naturePizz) {
                case "creme" :
                    p = new PizzaCreme();
                    break;
                case "tomate" :
                    p = new PizzaTomate();
                    break;
                default :
                    p = new PizzaTomate(); //faire une exception ?
            }
            listPizza.add(p);
            nbPizza++;
            calculPrixCommande();
            notifierObservateur();
        }
    }

    public void setNumPizzaCourante(int numPizza) {
        if (numPizza < 5) numPizzaCourante = numPizza;
        notifierObservateur();
    }

    public void calculPrixCommande() {
        double prix = 0;
        for (Pizza p : listPizza) {
            prix += p.cout();
        }
        this.prixCommande = prix * taux;
    }

    public void setFidelite(StrategyFidelite s) {
        this.taux = s.getTaux();
        notifierObservateur();
    }

    public int getNbPizza() {
        return nbPizza;
    }

    public ArrayList<Pizza> getListPizza() {
        return listPizza;
    }

    public int getNumPizzaCourante() {
        return numPizzaCourante;
    }

    public double getPrixCommande() {
        return prixCommande * taux;
    }

    public void choixIngredient(int choix) {
        Pizza p = null;
        Pizza courante = listPizza.get(numPizzaCourante);
        switch (choix) {
            case 1 :
                p = new PizzaFromage(courante);
                break;
            case 2 :
                p = new PizzaChampignons(courante);
                break;
            case 3 :
                p = new PizzaChorizo(courante);
                break;
            case 4 :
                p = new PizzaOeuf(courante);
                break;
            case 5 :
                p = new PizzaOignons(courante);
                break;
            case 6 :
                p = new PizzaOlivesN(courante);
                break;
            case 7 :
                p = new PizzaOlivesV(courante);
                break;
            case 8 :
                p = new PizzaRoquette(courante);
                break;
            default:
        }
        listPizza.set(numPizzaCourante, p);
        notifierObservateur();
    }

}
