package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.*;

public class App {
    public void main(String[] args){
        Product product1 = new DiscountedProduct("product1",100,10);
        Product product2 = new FixPriceProduct("product2");
        Product product3 = new SimpleProduct("product3",150);
        Product product4 = new SimpleProduct("product4",125);
        Product product5 = new DiscountedProduct("product5",350,10);

        ProductBasket basket = new ProductBasket();
        basket.add(product1).add(product2).add(product3).add(product4).add(product5);

        basket.allPrint();
        IO.println();
        IO.println("cost: " + basket.getCost());
        IO.println();
        IO.println(basket.checkProductForName("product2"));
        IO.println();
        IO.println(basket.deleteProductToName("product2").getFirst().toString());

        IO.println("______________________________________________");

        SearchEngine engine = new SearchEngine();

        engine.add(new Article("3", "description, description"));
        engine.add(new Article("2", " d d d"));
        engine.add(new Article("1", "description"));

        Set<Searchable> searchables = engine.search("description");

        for (Searchable item: searchables)
            IO.println(item.getStringRepresentation());

        IO.println();

        engine.add(new Article("4", "Описания"));
        engine.add(new Article("1", "description"));
        engine.add(new Article("10", "description"));
        engine.add(new Article("11", "description"));

        searchables = engine.search("description");

        for (Searchable item: searchables)
            IO.println(item.getStringRepresentation());

        IO.println();

        engine.add(new Article("100", "Описания"));
        engine.add(new Article("103", "description"));
        engine.add(new Article("101", "description"));
        engine.add(new Article("102", "description"));

        searchables = engine.search("description");

        for (Searchable item: searchables)
            IO.println(item.getStringRepresentation());
    }
}
