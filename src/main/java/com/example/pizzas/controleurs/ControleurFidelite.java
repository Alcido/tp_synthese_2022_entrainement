package com.example.pizzas.controleurs;

import com.example.pizzas.modele.ModeleCommande;
import com.example.pizzas.strategy.ClientAbonnement;
import com.example.pizzas.strategy.ClientCarte;
import com.example.pizzas.strategy.ClientNouveau;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;

public class ControleurFidelite implements EventHandler<ActionEvent> {

    private ModeleCommande mod;

    public ControleurFidelite(ModeleCommande mod) {
        this.mod = mod;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        ComboBox<String> c = (ComboBox) actionEvent.getSource();
        switch (c.getValue()) {
            case "Nouveau client" :
                mod.setFidelite(new ClientNouveau());
                break;
            case "Client adhérent":
                mod.setFidelite(new ClientAbonnement());
                break;
            case "Cliente avec carte":
                mod.setFidelite(new ClientCarte());
                break;
            default:
        }
    }
}
