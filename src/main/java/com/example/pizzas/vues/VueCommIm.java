package com.example.pizzas.vues;

import com.example.pizzas.MyImage;
import com.example.pizzas.modele.ModeleCommande;
import com.example.pizzas.modele.Sujet;
import com.example.pizzas.pizza.Pizza;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class VueCommIm extends GridPane implements Observateur {

    private ModeleCommande mod;

    public VueCommIm(ModeleCommande mod) {
        super();
        this.mod = mod;
        this.setPadding(new Insets(15));
        this.setHgap(25);
//        Image mim = new Image("file:images/fond_creme.png", true);
//        Image ing = new Image("file:images/ing_fromage.png", true);
//        for (int i = 0; i < 4; i++) {//Affiche 4 fois la meme pizza de base dans le JPanel courant
//            MyImage myIm = new MyImage("file:images/fond_tomate.png", null);
//            //myIm.superposer("/ing_fromage.png"); //Permet de superposer un ingrédient
//            this.add(myIm.getSp(), i, 1);
//            Rectangle rect = new Rectangle(200, 200, Color.rgb(255, 255, 255, 0.2)); // création d'un rectangle entourant l'image
//            rect.setStroke(Color.BLACK);
//            myIm.getSp().getChildren().add(rect);
        }

    @Override
    public void actualiser(Sujet s) {
        ModeleCommande mod = (ModeleCommande) s;
        int i = 0;
        for (Pizza p : mod.getListPizza()) {
            if (p.getPizzaIm().getSp().getChildren().getLast() instanceof Rectangle) {
                p.getPizzaIm().getSp().getChildren().removeLast();
            }
        }
        this.getChildren().clear();
        for (Pizza p : mod.getListPizza()) {
            MyImage im = p.getPizzaIm();
            this.add(im.getSp(), i, 1);
            if (i==mod.getNumPizzaCourante()) {
                Rectangle rect= new Rectangle(200,200, Color.rgb(255,255,255,0.2)); // création d'un rectangle entourant l'image
                rect.setStroke(Color.BLACK);
                im.getSp().getChildren().add(rect);
            }
            i++;
        }
    }
}
