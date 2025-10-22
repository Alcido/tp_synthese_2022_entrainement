package com.example.pizzas.controleurs;

import com.example.pizzas.modele.ModeleCommande;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

public class ControlPizzaCour implements EventHandler<MouseEvent> {

    private ModeleCommande mod;

    public ControlPizzaCour(ModeleCommande mod) {
        this.mod = mod;
    }

    @Override
    public void handle(MouseEvent a) {
        int x = (int)a.getX();
        int numPizzaSelect = x/225;
        mod.setNumPizzaCourante(numPizzaSelect);
    }


}
