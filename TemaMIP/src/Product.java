public sealed interface Product permits Food, Drink{
    static final double TVA = 0.09;
    String getName();
    double getPrice();

}
