package com.example;

import com.example.model.Address;
import com.example.model.User;
import com.example.service.UserService;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        UserService service = new UserService();
        Scanner scanner = new Scanner(System.in);
        service.deleteAll();
        service.initTables();
        initData(service);

        while (true) {
            System.out.println("""
                    Выберите пункт:
                    1 - Удалить пользователя по ID
                    2 - Удалить пользователя с адресом
                    3 - Удалить всех пользователей
                    4 - Вывести всех пользователей
                    5 - Вывести пользователя по ID
                    6 - Обновить пользователя
                    7 - Вывести пользователей по дому
                    0 - Выход
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.println("Введите ID:");
                    UUID id = UUID.fromString(scanner.nextLine());
                    service.deleteUserWithAddress(id);
                }
                case 2 -> {
                    System.out.println("Введите ID:");
                    UUID id = UUID.fromString(scanner.nextLine());
                    service.deleteUserWithAddress(id);
                }
                case 3 -> service.deleteAll();
                case 4 -> {
                    for (User user : service.findAllWithAddress()) {

                        System.out.println("ID: " + user.getId());

                        if (user.getAddress() != null) {
                            System.out.println(
                                    user.getFirstName() + " " +
                                            user.getLastName() + ", возраст: " +
                                            user.getAge() + ", адрес: " +
                                            user.getAddress().getCity() + ", " +
                                            user.getAddress().getStreet() + ", дом " +
                                            user.getAddress().getHouse()
                            );
                        } else {
                            System.out.println(
                                    user.getFirstName() + " " +
                                            user.getLastName() + ", возраст: " +
                                            user.getAge() + " (без адреса)"
                            );
                        }

                        System.out.println("----------------------");
                    }
                }
                case 5 -> {
                    System.out.println("Введите ID:");
                    UUID id = UUID.fromString(scanner.nextLine());
                    System.out.println(service.findById(id));
                }
                case 6 -> {
                    System.out.println("Введите ID:");
                    UUID id = UUID.fromString(scanner.nextLine());
                    System.out.println("Имя:");
                    String name = scanner.nextLine();
                    System.out.println("Фамилия:");
                    String last = scanner.nextLine();
                    System.out.println("Возраст:");
                    int age = Integer.parseInt(scanner.nextLine());

                    service.update(new User(id, name, last, age));
                }
                case 7 -> {
                    System.out.println("Дом:");
                    int house = Integer.parseInt(scanner.nextLine());
                    service.findUsersByHouse(house)
                            .forEach(System.out::println);
                }
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Ошибка!");
            }
        }
    }

    private static void initData(UserService service) {
        service.createUserWithAddress(
                new User(UUID.randomUUID(), "Джон", "Сина", 30),
                new Address(UUID.randomUUID(), "Засловново", "Булгакова", 108, null)
        );
        service.createUserWithAddress(
                new User(UUID.randomUUID(), "Настя", "Рыбка", 25),
                new Address(UUID.randomUUID(), "Засловново", "Булгакова", 108, null)
        );
        service.createUserWithAddress(
                new User(UUID.randomUUID(), "Джони", "Синс", 25),
                new Address(UUID.randomUUID(), "Тверь", "Победителей", 256, null)
        );
        service.createUserWithAddress(
                new User(UUID.randomUUID(), "Геральт", "Ривийский", 56),
                new Address(UUID.randomUUID(), "Бурлеск", "Фантазеров", 1, null)
        );
    }
}