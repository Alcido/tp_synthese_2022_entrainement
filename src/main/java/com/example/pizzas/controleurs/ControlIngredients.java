package com.example.pizzas.controleurs;

import com.example.pizzas.decorateur.*;
import com.example.pizzas.modele.ModeleCommande;
import com.example.pizzas.pizza.Pizza;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;

public class ControlIngredients implements EventHandler<ActionEvent> {

    private ModeleCommande mod;

    public ControlIngredients(ModeleCommande mod) {
        this.mod = mod;
    }

    @Override
    public void handle(ActionEvent e) {
        Button b = (Button) e.getSource();
        if (mod.getNumPizzaCourante() >= 0 && !mod.getListPizza().isEmpty()) {
            switch (b.getText()) {
                case "Fromage":
                    mod.choixIngredient(1);
                    break;
                case "Champignons":
                    mod.choixIngredient(2);
                    break;
                case "Chorizo":
                    mod.choixIngredient(3);
                    break;
                case "Oeuf":
                    mod.choixIngredient(4);
                    break;
                case "Oignons":
                    mod.choixIngredient(5);
                    break;
                case "Olives noires":
                    mod.choixIngredient(6);
                    break;
                case "Olives vertes":
                    mod.choixIngredient(7);
                    break;
                case "Roquette":
                    mod.choixIngredient(8);
                    break;
            }
        }
    }

}
