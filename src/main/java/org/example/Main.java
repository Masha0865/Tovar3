package org.example;


import java.util.List;
import java.util.Scanner;

public class Main {
    private static Store store = new Store();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        addSampleProducts();
        run();
    }

    private static void addSampleProducts() {
        store.addProduct(new Product("P001", "Цемент М500", 450.0, 100));
        store.addProduct(new Product("P002", "Кирпич", 25.0, 5000));
        store.addProduct(new Product("P003", "Доска", 350.0, 200));
        store.addProduct(new Product("P004", "Краска", 1200.0, 50));
    }

    private static void run() {
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> showProducts();
                case 2 -> addProduct();
                case 3 -> sellProduct();
                case 4 -> findProduct();
                case 5 -> showTotalValue();
                case 6 -> removeProduct();
                case 0 -> {
                    System.out.println("Выход");
                    return;
                }
                default -> System.out.println("Неверный выбор");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nСТРОИТЕЛЬНЫЙ МАГАЗИН");
        System.out.println("1. Показать все товары");
        System.out.println("2. Добавить товар");
        System.out.println("3. Продать товар");
        System.out.println("4. Найти товар");
        System.out.println("5. Общая стоимость");
        System.out.println("6. Удалить товар");
        System.out.println("0. Выход");
        System.out.print("Выберите: ");
    }

    private static void showProducts() {
        List<Product> products = store.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("Товаров нет");
            return;
        }

        System.out.println("\nТОВАРЫ ");
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Всего: " + store.getProductCount() + " товаров");
    }

    private static void addProduct() {
        System.out.print("ID товара: ");
        String id = scanner.nextLine();

        System.out.print("Название: ");
        String name = scanner.nextLine();

        System.out.print("Цена: ");
        double price = scanner.nextDouble();

        System.out.print("Количество: ");
        int quantity = scanner.nextInt();

        store.addProduct(new Product(id, name, price, quantity));
        System.out.println("Товар добавлен");
    }

    private static void sellProduct() {
        System.out.print("ID товара: ");
        String id = scanner.nextLine();

        Product product = store.findProduct(id);
        if (product == null) {
            System.out.println("Товар не найден");
            return;
        }

        System.out.println("Товар: " + product);
        System.out.print("Сколько продать: ");
        int amount = scanner.nextInt();

        if (product.sell(amount)) {
            System.out.println("Продано успешно");
            System.out.println("Осталось: " + product.getQuantity());
        } else {
            System.out.println("Недостаточно товара");
        }
    }

    private static void findProduct() {
        System.out.print("ID товара: ");
        String id = scanner.nextLine();

        Product product = store.findProduct(id);
        if (product != null) {
            System.out.println("Найден: " + product);
        } else {
            System.out.println("Товар не найден");
        }
    }

    private static void showTotalValue() {
        System.out.printf("Общая стоимость товаров: %.2f руб.\n", store.getTotalValue());
    }

    private static void removeProduct() {
        System.out.print("ID товара для удаления: ");
        String id = scanner.nextLine();

        store.removeProduct(id);
        System.out.println("Товар удален");
    }
}