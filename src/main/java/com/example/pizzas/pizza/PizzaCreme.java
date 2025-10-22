package com.example.pizzas.pizza;

import com.example.pizzas.MyImage;

public class PizzaCreme implements Pizza{

    private double prix;
    private String nomIm;
    private String description;
    private MyImage myIm;


    public PizzaCreme() {
        prix = 6;
        nomIm = "file:images/fond_creme.png";
        description = "pizza base creme";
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
