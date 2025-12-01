package org.restaurant.products;

public sealed interface Product permits Food, Drink {

    String getName();
    double getPrice();

}

