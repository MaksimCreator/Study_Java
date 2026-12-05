package org.skypro.skyshop;

import org.skypro.skyshop.Interface.Searchable;

import java.util.Comparator;

public class SetComparatorInverse implements Comparator<Searchable> {

    @Override
    public int compare(Searchable first, Searchable second) {
        String nameFirst = first.getName();
        String nameSecond = second.getName();

        int firstLength = nameFirst.length();
        int secondLength = nameSecond.length();
        int resultComparison = Integer.compare(secondLength,firstLength);

        if(resultComparison == 0) {
            return first.compareTo(nameSecond);
        }

        return resultComparison;
    }
}
