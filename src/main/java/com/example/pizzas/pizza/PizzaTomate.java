package com.example.pizzas.pizza;

import com.example.pizzas.MyImage;

public class PizzaTomate implements Pizza {

    private double prix;
    private String nomIm;
    private String description;
    private MyImage myIm;

    public PizzaTomate() {
        prix = 5;
        nomIm = "file:images/fond_tomate.png";
        description = "pizza base tomate";
        myIm = new MyImage(nomIm, null);
    }

    @Override
    public MyImage getPizzaIm() {
        return myIm;
    }

    @Override
    public double cout() {
        return prix;
    }

    @Override
    public String getDescription() {
        return description;
    }
}
