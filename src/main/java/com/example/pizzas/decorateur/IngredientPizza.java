package com.example.pizzas.decorateur;

import com.example.pizzas.MyImage;
import com.example.pizzas.pizza.Pizza;

public class IngredientPizza implements Pizza {

    private double prix;
    private String description;
    private String nomIm;
    private Pizza pizza;

    public IngredientPizza(Pizza p, double d, String n, String desc) {
        this.pizza = p;
        this.description = desc;
        this.nomIm = n;
        this.prix = d;
    }

    public String getDescription() {
        String s = pizza.getDescription() + " - " + this.description;
        System.out.println(s);
        return s;
    }

    public double cout() {
        return pizza.cout() + this.prix;
    }
//scruzlara
    public MyImage getPizzaIm() {
        pizza.getPizzaIm().superposer(this.nomIm);
        return pizza.getPizzaIm();
    }

}
