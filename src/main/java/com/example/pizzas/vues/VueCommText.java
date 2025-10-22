package com.example.pizzas.vues;

import com.example.pizzas.decorateur.PizzaFromage;
import com.example.pizzas.modele.ModeleCommande;
import com.example.pizzas.modele.Sujet;
import com.example.pizzas.pizza.Pizza;
import javafx.scene.control.Label;

public class VueCommText extends Label implements Observateur {

    private ModeleCommande mod;

    public VueCommText(ModeleCommande mod) {
        super("Aucune commande en cours");
        this.mod = mod;
    }

    @Override
    public void actualiser(Sujet s) {
        StringBuilder str = new StringBuilder();
        int i = 0;
        for (Pizza p : ((ModeleCommande)s).getListPizza()) {
            str.append(" - Pizza ").append(i).append(" : ").append(String.format("%.2f",p.cout())).append("\n").append(p.getDescription()).append("\n");
            i++;
        }
        this.setText(str.toString());
    }
}
