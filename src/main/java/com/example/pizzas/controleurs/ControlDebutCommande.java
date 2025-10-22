package com.example.pizzas.controleurs;

import com.example.pizzas.modele.ModeleCommande;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;

public class ControlDebutCommande implements EventHandler<ActionEvent> {

    private ModeleCommande mod;

    public ControlDebutCommande(ModeleCommande mod) {
        this.mod = mod;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button b = (Button)actionEvent.getSource();
        switch (b.getText()) {
            case " Ajouter une pizza fond creme " :
                mod.ajouterPizza("creme");
                break;
            case " Ajouter une pizza fond tomate " :
                mod.ajouterPizza("tomate");
                break;
            default:
        }
    }
}
