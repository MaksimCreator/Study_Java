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
        int cost = 0;

        for(LinkedList<Product> list: products.values()) {
            for (Product product : list) {
                cost += product.getPrice();
            }
        }

        return cost;
    }

    public void allPrint(){         // Нарущения SRP класс зависить от разных акторов
        int countSpecialProduct = 0;

        if(products.isEmpty()){
            IO.println("в корзине пусто");
            return;
        }

        for(LinkedList<Product> list: products.values()) {
            for (Product product : list) {
                if (product.isSpecial()) {
                    countSpecialProduct += 1;
                }

                IO.println(product.toString());
            }
        }

        IO.print("Итого: ");
        IO.println(getCost());
        IO.print("Специальных товаров: ");
        IO.println(countSpecialProduct);
    }

    public boolean checkProductForName(String name){
        for(LinkedList<Product> list: products.values()){
            for(Product product: list){
                if(Objects.equals(product.getName(),name)) {
                    return true;
                }
            }
        }

        return false;
    }

    public List<Product> deleteProductToName(String name){
        List<Product> removedProducts = new LinkedList<>();
        Product product;

        for(LinkedList<Product> list: products.values()) {
            Iterator<Product> iterator = list.iterator();


            while (iterator.hasNext()) {
                product = iterator.next();

                if (product.getName().equals(name)) {
                    iterator.remove();
                    removedProducts.add(product);
                }
            }
        }

        return removedProducts;
    }

    public void clear() { products.clear(); }
}