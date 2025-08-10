package com.example;

import com.example.dao.UserDao;
import com.example.dao.UserDaoImpl;
import com.example.entity.User;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final UserDao userDao = new UserDaoImpl();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n1. Create User");
            System.out.println("2. Read User");
            System.out.println("3. Read All Users");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка

            switch (choice) {
                case 1:
                    System.out.print("Name: "); String name = scanner.nextLine();
                    System.out.print("Email: "); String email = scanner.nextLine();
                    System.out.print("Age: "); int age = scanner.nextInt();
                    User user = new User(name, email, age);
                    userDao.create(user);
                    System.out.println("User created: " + user);
                    break;
                case 2:
                    System.out.print("User id: "); Long id = scanner.nextLong();
                    User readUser = userDao.read(id);
                    System.out.println(readUser != null ? readUser : "Not found");
                    break;
                case 3:
                    List<User> users = userDao.readAll();
                    if(users != null) users.forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("User id to update: "); Long idToUpdate = scanner.nextLong(); scanner.nextLine();
                    User userToUpdate = userDao.read(idToUpdate);
                    if(userToUpdate == null) { System.out.println("Not found"); break; }
                    System.out.print("New name: "); userToUpdate.setName(scanner.nextLine());
                    System.out.print("New email: "); userToUpdate.setEmail(scanner.nextLine());
                    System.out.print("New age: "); userToUpdate.setAge(scanner.nextInt());
                    userDao.update(userToUpdate);
                    System.out.println("Updated: " + userToUpdate);
                    break;
                case 5:
                    System.out.print("User id to delete: "); Long idToDelete = scanner.nextLong();
                    User u = userDao.read(idToDelete);
                    if(u != null) {
                        userDao.delete(u);
                        System.out.println("Deleted.");
                    } else System.out.println("Not found");
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        }
        scanner.close();
    }
}
