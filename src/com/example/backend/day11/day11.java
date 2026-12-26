package com.example.backend.day11;
import java.util.*;

//
class  Product {
    private final int id;
    private final String name;
    private final double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    double getPrice() {
        return price;
    }
}

class Store {                                   // no extends
    private final HashMap<Product, Integer> stock = new HashMap<>();

    void addStock(Product p, int quantity) {
        stock.put(p, getStock(p) + quantity);
    }
    int getStock(Product p) {
        return stock.getOrDefault(p, 0);
    }
    void take(Product p, int quantity) throws OutOfStockException {
        if (quantity > getStock(p)) {
            throw new OutOfStockException(p + ": only " + getStock(p) + " left");
        }
        stock.put(p, getStock(p) - quantity);
    }
}
class OutOfStockException extends Exception{
    OutOfStockException(String message){
        super(message);
    }
}

class Cart {
    private final Store store;
    private final HashMap<Product, Integer> items = new HashMap<>();
    // TODO 1: constructor takes a Store
    Cart(Store store){
        this.store=store;
    }
    // TODO 2: add(Product p, int quantity): refuse below 1, store.take(...), then add to items
    void add(Product p,int quantity) throws IllegalArgumentException,OutOfStockException {
//
        if(quantity<1  ) {
            throw new IllegalArgumentException("");
        }
        if(quantity>store.getStock(p)){
            throw new OutOfStockException("");
        }


            if (items.containsKey(p)) {
                items.put(p, items.get(p) + quantity);
                store.take(p, quantity);
            } else {
                items.put(p, quantity);
                store.take(p, quantity);
            }

    }
    // TODO 3: remove(Product p): items.remove(p) gives the quantity, return it with store.addStock
    void remove(Product p) {
        if (!items.containsKey(p)) return;     // nothing to remove
        Integer quantity = items.remove(p);
        if (quantity != null) {
            store.addStock(p, quantity);
        }
    }
    // TODO 4: total(): loop over items.keySet(), price * quantity
    double total(){
        double total=0;
        for (Product i:items.keySet()){
            total += i.getPrice() * items.get(i);
        }
        return total;

    }

}


public class day11{
    static String tryAdd(Cart cart, Product p, int quantity) {
        try {
            cart.add(p, quantity);
            return "OK";
        } catch (OutOfStockException e) {
            return "OUT_OF_STOCK";
        } catch (IllegalArgumentException e) {
            return "BAD_INPUT";
        }
    }
        static void check(String test, Object expected, Object actual) {
            String result = expected.equals(actual) ? "PASS" : "FAIL";
            System.out.println(result + "  " + test + "  expected " + expected + ", got " + actual);
        }

    public static void main(String[] args) {
//        Product apple = new Product(1, "Apple", 22.5);
//        Product orange = new Product(2, "Orange", 32);
//
//        Store store = new Store();
//        store.addStock(apple, 5);
//        store.addStock(orange, 1);
//
//        Cart ravi = new Cart(store);
//        Cart asha = new Cart(store);
//
//        check("1 add 2 apples", "OK", tryAdd(ravi, apple, 2));
//        check("1 stock", 3, store.getStock(apple));
//        check("1 total", 45.0, ravi.total());
//
//        check("2 add 1 more", "OK", tryAdd(ravi, apple, 1));
//        check("2 stock", 2, store.getStock(apple));
//        check("2 total", 67.5, ravi.total());
//
//        check("3 too many", "OUT_OF_STOCK", tryAdd(ravi, apple, 9));
//        check("3 stock same", 2, store.getStock(apple));
//
//        check("4 quantity 0", "BAD_INPUT", tryAdd(ravi, apple, 0));
//
//        check("5 last orange", "OK", tryAdd(ravi, orange, 1));
//        check("5 total", 99.5, ravi.total());
//
//        check("6 Asha refused", "OUT_OF_STOCK", tryAdd(asha, orange, 1));
//        check("6 Asha total", 0.0, asha.total());
//
//        ravi.remove(orange);
//        check("7 orange back", 1, store.getStock(orange));
//        check("7 total", 67.5, ravi.total());
//
//        check("8 Asha gets it", "OK", tryAdd(asha, orange, 1));
//        check("8 Asha total", 32.0, asha.total());

//        asha.remove(apple);
//        check("9 stock same", 2, store.getStock(apple));
//
//        check("10 same id", 2, store.getStock(new Product(1, "Green Apple", 50)));
//    }

        HashMap<Product, Integer> m = new HashMap<>();
        Product p = new Product(1, "Apple", 22);
        m.put(p, 5);
        p.id = 99;
        System.out.println(m.get(p));     // guess
        System.out.println(m.size());     // guess
    }


}