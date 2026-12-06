package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;

import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {
    private final Set<Searchable> searchables = new HashSet<>();

    public void add(Searchable searchable){
        if(searchable == null)
            throw new NullPointerException();

        searchables.add(searchable);
    }

    public Set<Searchable> search(String text){
        return searchables.stream()
                .filter(searchable -> searchable.searchTerm().contains(text))
                .collect(Collectors.toCollection(() -> new TreeSet<Searchable>(new SetComparatorInverse())));
    }

    public Searchable findBestAccordanceText(String text) {
        if(text == null) {
            throw new NullPointerException();
        }
        if(text.isBlank()){
            throw new IllegalArgumentException();
        }

        Set<Searchable> coincidences = this.search(text);
        Searchable bestSearchable = null;

        int maxCount = -1;

        for (Searchable item: coincidences) {
            int count = 0;
            String term = item.searchTerm();

            for (int i = 0; i <= term.length() - text.length(); i++) {
                if (term.startsWith(text, i))
                    count++;
            }

            if (count > maxCount) {
                maxCount = count;
                bestSearchable = item;
            }
        }

        if(bestSearchable == null)
            throw new BestResultNotFound();

        return bestSearchable;
    }
}