package org.example;

public sealed interface Product permits Food, Drink{

    String getName();
    double getPrice();

}

