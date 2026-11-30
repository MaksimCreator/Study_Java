package org.skypro.skyshop.Interface;

public interface Searchable extends Comparable {
    String searchTerm();
    String getContent();
    String getName();

    default String getStringRepresentation(){
        return "Имя " + searchTerm() + " — объекта\nтип " + getContent() + " — объекта";
    }

    @Override
    default int compareTo(Object compare){
        if(compare instanceof String == false) {
            throw new IllegalArgumentException();
        }
        if(getName().isBlank()){
            throw new IllegalArgumentException();
        }

        String name = getName();
        int nameLength = name.length();
        int value = 0;
        char letterCompare, letterThis;

        for(int i = 0; i < nameLength; i++){
            letterThis = name.charAt(i);
            letterCompare = ((String) compare).charAt(i);
            value = (int)letterThis - (int)letterCompare;

            if(value != 0){
                break;
            }
        }

        return value;
    }
}
