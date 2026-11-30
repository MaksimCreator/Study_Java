package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;

public class Article implements Searchable {
    private final String name;
    private final String description;

    public String getName() { return name; }

    public String searchTerm() { return toString(); }

    public String getContent() { return "ARTICLE"; }

    public Article(String name,String description){
        this.name = name;
        this.description = description;
    }

    @Override
    public boolean equals(Object name) { return this.name.equals((name)); }

    @Override
    public int hashCode() { return name.hashCode(); }

    @Override
    public String toString() { return name + "\n" + description; }
}
