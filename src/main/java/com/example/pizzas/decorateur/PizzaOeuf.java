package com.example.pizzas.decorateur;

import com.example.pizzas.pizza.Pizza;

public class PizzaOeuf extends IngredientPizza {

    public PizzaOeuf(Pizza p) {
        super(p, 0.7, "file:images/ing_oeuf.png", "oeuf");
    }
}
