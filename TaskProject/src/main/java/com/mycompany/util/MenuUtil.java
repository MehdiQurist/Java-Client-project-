package com.mycompany.util;

import java.util.Scanner;

public class MenuUtil {

    public static void login() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Username:");
        String username = sc.nextLine();

        Scanner sc2 = new Scanner(System.in);
        System.out.println("Password:");
        String password = sc2.nextLine();

        if (username.equalsIgnoreCase("admin") && password.equals("mehdi12345")) {
            selectMenu();
        } else {
            System.out.println("Login or password incorrect!");
            MenuUtil.login();
        }
    }

    public static void selectMenu() throws Exception {
        System.out.println("Please select menu:");
        Menu.showAllMenu();

        Scanner sc = new Scanner(System.in);
        int selectedMenuNumber = sc.nextInt();

        Menu selectedMenu = Menu.find(selectedMenuNumber);
        selectedMenu.process();
    }
}
