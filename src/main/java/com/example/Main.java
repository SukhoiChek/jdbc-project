package com.example;

import dao.UserDao;
import entity.User;
import entity.UserAddress;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        UserDao userDao = new UserDao();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nВыбери действие:");
            System.out.println("1 - Создать пользователя");
            System.out.println("2 - Показать всех");
            System.out.println("3 - Найти по ID");
            System.out.println("4 - Обновить возраст");
            System.out.println("5 - Удалить по ID");
            System.out.println("0 - Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Имя: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Фамилия: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Возраст: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Город: ");
                    String city = scanner.nextLine();

                    System.out.print("Улица: ");
                    String street = scanner.nextLine();

                    System.out.print("Дом: ");
                    String house = scanner.nextLine();

                    UserAddress address = new UserAddress(city, street, house);
                    User user = new User(firstName, lastName, age);
                    user.setAddress(address);

                    userDao.save(user);
                }

                case 2 -> userDao.getAll().forEach(System.out::println);

                case 3 -> {
                    System.out.print("ID: ");
                    Long id = scanner.nextLong();

                    User user = userDao.getById(id);
                    System.out.println(user);
                }

                case 4 -> {
                    System.out.print("ID: ");
                    Long id = scanner.nextLong();

                    User user = userDao.getById(id);

                    if (user != null) {
                        System.out.print("Новый возраст: ");
                        int age = scanner.nextInt();

                        user.setAge(age);
                        userDao.update(user);
                    } else {
                        System.out.println("Пользователь не найден");
                    }
                }

                case 5 -> {
                    System.out.print("ID: ");
                    Long id = scanner.nextLong();

                    userDao.delete(id);
                }

                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }

                default -> System.out.println("Неверный выбор");
            }
        }
    }
}