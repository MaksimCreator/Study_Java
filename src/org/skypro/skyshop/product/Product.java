package org.skypro.skyshop.product;

import org.skypro.skyshop.Interface.Searchable;

public abstract class Product implements Searchable {
    private final String name;

    public abstract int getPrice();

    public String getName() { return name; }

    public String searchTerm(){ return name; }

    public String getContent(){ return "PRODUCT"; }

    public Product(String name){
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException();
        }

        this.name = name;
    }

    public abstract boolean isSpecial();

    @Override
    public boolean equals(Object name) {
        if(name instanceof String == false)
        throw new IllegalArgumentException();

        return this.name.equals((name));
    }

    @Override
    public int hashCode() { return name.hashCode(); }

    @Override
    public abstract String toString();
}
