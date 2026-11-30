package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.*;

public class App {
    public void main(){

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
