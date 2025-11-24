import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

enum Category {
    APERITIVE,
    FEL_PRINCIPAL,
    DESERT,
    BAUTURI_RACORITOARE,
    BAUTURI_ALCOOLICE,
    ALTE_BAUTURI,
    PIZZA_CUSTOMIZABILA
}


public class Main {

    public static void alegereOptiuni(Category cat, TreeMap<Category, ArrayList<Optional<Product>>> products, Order order) {
        var prods = products.get(cat);
        AtomicInteger index = new AtomicInteger(1);
        for(var prod : prods) {
            prod.ifPresent(value ->
            {System.out.println("Apasati " + index + " pentru a adauga in comanda: " + value.getName()); index.getAndIncrement();});
        }
        System.out.println("Apasati un numar in afara intervalului pentru a iesi din meniul \"" + cat + "\".");

        while(true) {
            var scanner = new Scanner(System.in);
            var choiceIndex = scanner.nextInt();
            if (choiceIndex <= 0 || choiceIndex > prods.size()) {
                System.out.println("Iesire din meniul \"" + cat + "\".");
                return;
            }
            prods.get(choiceIndex - 1).ifPresent(value -> {
                System.out.println("Ati adaugat in comanda: " + value.getName());
                order.addProduct(value, 1);
            });
        }
    }
    public static void buildPizza(Order order) {
        boolean choosing = true;
        double price = 0.0;
        int weight = 0;
        ArrayList<String> ingredients = new ArrayList<>();
        Dough dough = null;
        var scanner = new Scanner(System.in);
        int choice;

        System.out.println("Apasati 1 pentru a alege blat subtire sau 2 pentru a alege blat pufos.");
        while(choosing) {
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    dough = Dough.CRISPY;
                    price += 20.0;
                    weight += 150;
                    choosing = false;
                    break;
                case 2:
                    dough = Dough.FLUFFY;
                    price += 20.0;
                    weight += 150;
                    choosing = false;
                    break;
                default:
                    System.out.println("optiune invalida, incercati din nou");
            }
        }
        choosing = true;
        System.out.println("Lista ingrediente:");
        System.out.println("> Mozzarela : 10.0 lei");
        System.out.println("> Cedar : 8.5 lei");
        System.out.println("> Masline : 6.5 lei");
        System.out.println("> Ciuperci : 5.5 lei");
        System.out.println("> Sunca : 6.0 lei");
        System.out.println("> Salam : 5.0 lei");
        System.out.println("> Sos de pizza : 5.0 lei");
        System.out.println("> Sos BBQ : 6.0 lei");
        System.out.println("> Ardei : 4.0 lei");
        while(choosing) {
            System.out.println("Apasati 1 pentru a adauga mozzarela");
            System.out.println("Apasati 2 pentru a adauga cedar");
            System.out.println("Apasati 3 pentru a adauga masline");
            System.out.println("Apasati 4 pentru a adauga ciuperci");
            System.out.println("Apasati 5 pentru a adauga sunca");
            System.out.println("Apasati 6 pentru a adauga salam");
            System.out.println("Apasati 7 pentru a adauga sos de pizza");
            System.out.println("Apasati 8 pentru a adauga sos BBQ");
            System.out.println("Apasati 9 pentru a adauga Ardei");
            System.out.println("Apasati orice alta tasta pentru a termina comanda");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Mozzarela adaugata");
                    ingredients.add("mozzarela");
                    price += 10.0;
                    weight += 50;
                    break;
                case 2:
                    System.out.println("Cedar adaugat");
                    ingredients.add("cedar");
                    price += 8.5;
                    weight += 50;
                    break;
                case 3:
                    System.out.println("Masline adaugate");
                    ingredients.add("masline");
                    price += 6.5;
                    weight += 50;
                    break;
                case 4:
                    System.out.println("Ciuperci adaugate");
                    ingredients.add("ciuperci");
                    price += 5.5;
                    weight += 50;
                    break;
                case 5:
                    System.out.println("Sunca adaugata");
                    ingredients.add("sunca");
                    price += 6.0;
                    weight += 50;
                    break;
                case 6:
                    System.out.println("Salam adaugat");
                    ingredients.add("salam");
                    price += 5.0;
                    weight += 50;
                    break;
                case 7:
                    System.out.println("Sos de pizza adaugat");
                    ingredients.add("sos de pizza");
                    price += 5.0;
                    weight += 20;
                    break;
                case 8:
                    System.out.println("Sos BBQ adaugat");
                    ingredients.add("sos BBQ");
                    price += 6.0;
                    weight += 20;
                    break;
                case 9:
                    System.out.println("Ardei adaugati");
                    ingredients.add("Ardei");
                    price += 4.0;
                    weight += 50;
                    break;
                default:
                    System.out.println("Comanda incheiata");
                    choosing = false;
            }
        }
        Food pizzaCustom = new Food.Builder("Pizza custom", price, weight)
                .chooseDough(dough)
                .addIngredients(ingredients)
                .build();
        order.addProduct(pizzaCustom, 1);

    }
    public static void main(String[] args) {

        TreeMap<Category, ArrayList<Optional<Product>>> products = new TreeMap<>();

        Order order = new Order();

        products.put(Category.APERITIVE, new ArrayList<>());
        products.put(Category.FEL_PRINCIPAL, new ArrayList<>());
        products.put(Category.DESERT, new ArrayList<>());
        products.put(Category.BAUTURI_RACORITOARE, new ArrayList<>());
        products.put(Category.BAUTURI_ALCOOLICE, new ArrayList<>());
        products.put(Category.ALTE_BAUTURI, new ArrayList<>());
        products.put(Category.PIZZA_CUSTOMIZABILA, new ArrayList<>());

        products.get(Category.FEL_PRINCIPAL).add(Optional.of(new Food("Pizza Margherita", 45.0, 450)));
        products.get(Category.FEL_PRINCIPAL).add(Optional.of(new Food("Paste Carbonara", 52.5, 400)));
        products.get(Category.BAUTURI_RACORITOARE).add(Optional.of(new Drink("Limonada", 15.0, 400)));
        products.get(Category.BAUTURI_RACORITOARE).add(Optional.of(new Drink("Pepsi", 13.0, 400)));
        products.get(Category.ALTE_BAUTURI).add(Optional.of(new Drink("Apa plata", 8.0, 500)));
        products.get(Category.ALTE_BAUTURI).add(Optional.of(new Drink("Apa carbogazoasa", 8.0, 500)));
        products.get(Category.DESERT).add(Optional.of(new Food("Cheesecake", 14.99, 100)));
        products.get(Category.APERITIVE).add(Optional.of(new Food("Salata de pui", 30.5, 400)));
        products.get(Category.BAUTURI_ALCOOLICE).add(Optional.of(new Drink("Bere", 15.0, 500)));
        products.get(Category.BAUTURI_ALCOOLICE).add(Optional.of(new Drink("Vin rosu", 25.0, 250)));
        products.get(Category.PIZZA_CUSTOMIZABILA).add(Optional.of(new Food("Pizza Customizabila", 55.5, 500)));

        var scanner = new Scanner(System.in);
        System.out.println("Selectati 1 pentru a incepe comanda sau 2 pentru interogari");
        var initialChoice = scanner.nextLine();
        switch (initialChoice) {
            case "1":
            while (true) {
                System.out.println("--- Meniul Restaurantului \"La Andrei\"---");
                for (var entry : products.entrySet()) {
                    System.out.println(entry.getKey());
                    for (Optional<Product> prod : entry.getValue()) {
                        prod.ifPresent(value -> System.out.println("> " + value.getName() + " - " + value.getPrice() +
                                (value instanceof Food ? " - Gramaj: " +
                                        ((Food) value).getWeight() + "g" : " - Volum: " + ((Drink) value).getVolume() + "ml")));
                    }
                }
                System.out.println("----------------------------------------");
                System.out.println("Apasati tasta 0 pentru a finaliza comanda");
                System.out.println("Apasati tasta 1 pentru a selecta un fel principal");
                System.out.println("Apasati tasta 2 pentru a selecta un aperitiv");
                System.out.println("Apasati tasta 3 pentru a selecta un desert");
                System.out.println("Apasati tasta 4 pentru a selecta o bautura racoritoare");
                System.out.println("Apasati tasta 5 pentru a selecta o bautura alcoolica");
                System.out.println("Apasati tasta 6 pentru a selecta un alt tip de bautura");
                System.out.println("Apasati tasta 7 pentru a comanda o pizza customizabila");
                System.out.println("Apasati tasta 8 pentru a iesi din aplicatie");
                var choice = scanner.nextLine();
                switch (choice) {
                        case "0":
                            if (order.products.isEmpty()) {
                                System.out.println("Nu ati comandat nimic.");
                                break;
                            }
                            double total = order.applyHappyHourDiscount(0.1);
                            System.out.println("Total de plata (fara TVA): " + total);
                            System.out.println("Total de plata (cu TVA): " + (total + total * Product.TVA));
                            System.out.println("Va multumim pentru comanda!");
                            order.products.clear();
                            return;
                        case "1":
                            alegereOptiuni(Category.FEL_PRINCIPAL, products, order);
                            break;
                        case "2":
                            alegereOptiuni(Category.APERITIVE, products, order);
                            break;
                        case "3":
                            alegereOptiuni(Category.DESERT, products, order);
                            break;
                        case "4":
                            alegereOptiuni(Category.BAUTURI_RACORITOARE, products, order);
                            break;
                        case "5":
                            alegereOptiuni(Category.BAUTURI_ALCOOLICE, products, order);
                            break;
                        case "6":
                            alegereOptiuni(Category.ALTE_BAUTURI, products, order);
                            break;
                        case "7":
                            buildPizza(order);
                            break;
                        case "8":
                            System.out.println("Iesire din aplicatie. La revedere!");
                            return;
                        default:
                            System.out.println("Optiune invalida. Va rugam incercati din nou.");
                    }
                }
            case "2":
                System.out.println("Pretul mediu al produselor din felul principal este: ");
                OptionalDouble medieFelPrincipal = products.get(Category.FEL_PRINCIPAL).stream()
                        .filter(Optional::isPresent)
                        .mapToDouble(prod -> prod.get().getPrice())
                        .average();
                medieFelPrincipal.ifPresentOrElse(
                        avg -> System.out.println(avg),
                        () -> System.out.println("Nu exista produse in aceasta categorie.")
                );
                System.out.println("Produse care costa mai mult decat 40 lei:");
                ArrayList<Product> produseScumpe = products.values().stream()
                        .flatMap(List::stream)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .filter(prod -> prod.getPrice() > 40.0)
                        .collect(Collectors.toCollection(ArrayList::new));
                for (Product prod : produseScumpe) {
                    System.out.println(prod.getName() + " - " + prod.getPrice() + " lei");
                }
                System.out.println("Bauturi non-alcoolice disponibile:");
                ArrayList<Product> bauturiNonAlcoolice = products.values().stream()
                        .flatMap(List::stream)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .filter(prod -> prod instanceof Drink &&
                                (!products.get(Category.BAUTURI_ALCOOLICE).contains(Optional.of(prod))))
                        .collect(Collectors.toCollection(ArrayList::new));
                for (Product prod : bauturiNonAlcoolice) {
                    System.out.println(prod.getName() + " - " + prod.getPrice() + " lei");
                }
                break;
            default:
                System.out.println("Optiune invalida. Inchiderea aplicatiei.");
        }
    }
}