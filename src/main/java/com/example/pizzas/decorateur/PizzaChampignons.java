package com.example.pizzas.decorateur;

import com.example.pizzas.pizza.Pizza;

public class PizzaChampignons extends IngredientPizza {

    public PizzaChampignons(Pizza p) {
        super(p, 0.5, "file:images/ing_champignons.png", "champignons");
    }

}
