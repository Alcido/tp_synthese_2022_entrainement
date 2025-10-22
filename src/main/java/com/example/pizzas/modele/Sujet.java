package com.example.pizzas.modele;

import com.example.pizzas.vues.Observateur;

public interface Sujet {

    public void enregistrerObservateur(Observateur o);
    public void supprimerObservateur(Observateur o);
    public void notifierObservateur();


}
