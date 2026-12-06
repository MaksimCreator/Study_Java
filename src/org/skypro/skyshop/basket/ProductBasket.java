package org.skypro.skyshop.basket;

import java.util.*;

import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private final Map<String,LinkedList<Product>> products = new HashMap<>();

    public ProductBasket add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException();
        }

        if (products.containsKey(product.getName()) == false){
            products.put(product.getName(), new LinkedList<>());
        }

        List list = products.get(product.getName());
        list.add(product);

        return this;
    }

    public int getCost(){
        return products.values()
                .stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    public void allPrint(){
        if(products.isEmpty()){
            IO.println("в корзине пусто");
            return;
        }

        int countSpecialProduct = products.values()
                .stream()
                .flatMap(Collection::stream)
                .peek(product -> IO.println(product.toString()))
                .filter(Product::isSpecial)
                .mapToInt( product -> 1)
                .sum();

        IO.print("Итого: ");
        IO.println(getCost());
        IO.print("Специальных товаров: ");
        IO.println(countSpecialProduct);
    }

    public boolean checkProductForName(String name){
        return products.values()
                .stream()
                .flatMap(Collection::stream)
                .anyMatch(product -> Objects.equals(product.getName(),name));
    }

    public List<Product> deleteProductToName(String name){
        List<Product> removedProducts = new LinkedList<>();

        products.values()
                .stream()
                .map(LinkedList::iterator)
                .filter(Iterator::hasNext)
                .forEach((iterator) -> {
                    Product product = iterator.next();

                    if(product.getName().equals(name)){
                        iterator.remove();
                        removedProducts.add(product);
                    }
                });

        return removedProducts;
    }

    public void clear() { products.clear(); }
}