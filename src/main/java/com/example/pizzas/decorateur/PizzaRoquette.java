package com.example.pizzas.decorateur;

import com.example.pizzas.pizza.Pizza;

public class PizzaRoquette extends IngredientPizza {

    public PizzaRoquette(Pizza p) {
        super(p, 0.45, "file:images/ing_roquette.png", "roquette");
    }
}
