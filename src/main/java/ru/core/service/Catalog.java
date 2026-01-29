package ru.core.service;

import ru.core.model.CatalogItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Catalog {
    private final List<CatalogItem> items = new ArrayList<>();

    public void addItem(CatalogItem item) {
        items.add(item);
    }

    public void showCatalog() {
        if (items.isEmpty()) {
            System.out.println("Каталог пуст");
            return;
        }
        System.out.println("\n--- КАТАЛОГ ТОВАРОВ ---");
        for (CatalogItem item : items) {
            System.out.println(item);
        }
        System.out.println("-----------------------\n");
    }

    public Optional<CatalogItem> findItemById(int id) {
        return items.stream()
                .filter(x -> x.getId() == id)
                .findFirst();
    }
}
