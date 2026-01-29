package ru.core;

import ru.core.service.Cart;
import ru.core.service.Catalog;
import ru.core.model.CatalogItem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        Cart cart = new Cart();
        Scanner scanner = new Scanner(System.in);

        catalog.addItem(new CatalogItem(1, "Книга 'Изучаем Java 2-е издание'", 1700.50, "Учебник по Java"));
        catalog.addItem(new CatalogItem(2, "Беспроводная оптическая игровая мышь", 5000.00, "Очень удобная мышь"));
        catalog.addItem(new CatalogItem(3, "USB флешка очень большого объема", 2500.70, "Очень большая флешка на 10 Тб"));

        while (true) {
            System.out.println("--- ИНТЕРНЕТ-МАГАЗИН ---");
            System.out.println("1. Показать товары каталога");
            System.out.println("2. Добавить товар в корзину");
            System.out.println("3. Показать корзину");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    catalog.showCatalog();
                    break;

                case "2":
                    try {
                        cart.addProductToCart(scanner, catalog);
                    }
                    catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    };
                    break;

                case "3":
                    cart.showCarts();
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Такой пункт меню отсутствует. Попробуйте снова.\n");
            }
        }

    }
}