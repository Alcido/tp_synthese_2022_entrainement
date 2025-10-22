package com.example.pizzas.vues;

import com.example.pizzas.modele.ModeleCommande;
import com.example.pizzas.modele.Sujet;
import javafx.scene.control.Label;

public class VuePrix extends Label implements Observateur {

    private ModeleCommande mod;

    public VuePrix(ModeleCommande mod) {
        super("Pas de commande en cours");
        this.mod = mod;
    }

    @Override
    public void actualiser(Sujet s) {
        ModeleCommande s1 = (ModeleCommande) s;
        this.setText("Prix total de votre commande : " + String.format("%.2f",s1.getPrixCommande()) + " euros");
    }
}
