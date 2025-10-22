package com.example.pizzas.decorateur;

import com.example.pizzas.pizza.Pizza;

public class PizzaFromage extends IngredientPizza {

    public PizzaFromage(Pizza p) {
        super(p, 0.75, "file:images/ing_fromage.png", "fromage");
    }

}
