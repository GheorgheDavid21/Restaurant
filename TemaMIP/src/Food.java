import java.util.ArrayList;

enum Dough {
    CRISPY,
    FLUFFY
}

public final class Food implements Product {

    private String name;
    private double price;
    private int weight;
    private ArrayList<String> ingredients;
    private Dough dough;
    public Food(String name, double price, int weight) {
        this.name = name;
        this.price = price;
        this.weight = weight;
    }
    private Food(Builder builder){
        this.name = builder.name;
        this.price = builder.price;
        this.weight = builder.weight;
        this.ingredients = builder.ingredients;
    }

    public static class Builder {
        private String name;
        private double price;
        private int weight;

        private ArrayList<String> ingredients  = new ArrayList<>();
        private Dough dough;

        public Builder(String name,  double price,  int weight) {
            this.name = name;
            this.price = price;
            this.weight = weight;
        }
        public Builder chooseDough(Dough dough) {
            this.dough = dough;
            return this;
        }
        public Builder addIngredients(ArrayList<String> ingredients) {
            this.ingredients=ingredients;
            return this;
        }
        public Food build(){
            return new Food(this);
        }
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public double getPrice() {
        return price;
    }
    public int getWeight() {
        return weight;
    }

}
