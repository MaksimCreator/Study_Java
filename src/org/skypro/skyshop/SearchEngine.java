package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;

import java.util.*;

public class SearchEngine {
    private final List<Searchable> searchables = new ArrayList<>();

    public void add(Searchable searchable){
        searchables.add(searchable);
    }

    public Map<String, ArrayList<Searchable>> search(String text){
        Map<String, ArrayList<Searchable>> other = new TreeMap<>();

        for(Searchable item: searchables){
            if(item == null){
                continue;
            }

            String name = item.searchTerm();
            if(name.contains(text)) {
                if(other.containsKey(name) == false){
                    other.put(name, new ArrayList<Searchable>());
                }

                ArrayList<Searchable> list = other.get(name);
                list.add(item);
            }
        }

        return other;
    }

    public Searchable findBestAccordanceText(String text) {
        if(text == null || text.isBlank())
            throw new IllegalArgumentException();

        Map<String,ArrayList<Searchable>> coincidences = this.search(text);
        Searchable bestSearchable = null;

        int maxCount = -1;

        for (ArrayList<Searchable> list: coincidences.values()){
            for (Searchable item: list) {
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
        }

        if(bestSearchable == null)
            throw new BestResultNotFound();

        return bestSearchable;
    }
}