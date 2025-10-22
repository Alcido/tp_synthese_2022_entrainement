package com.example.pizzas.decorateur;

import com.example.pizzas.pizza.Pizza;

public class PizzaOignons extends IngredientPizza {

    public PizzaOignons(Pizza p) {
        super(p, 0.4, "file:images/ing_oignons.png", "oignons");
    }
}
