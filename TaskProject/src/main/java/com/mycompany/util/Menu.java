package com.mycompany.util;

import com.mycompany.service.menu.MenuDeleteCustomerService;
import com.mycompany.service.menu.MenuDeleteCustomerService;
import com.mycompany.service.menu.MenuRegisterCustomerService;
import com.mycompany.service.menu.MenuRegisterCustomerService;
import com.mycompany.service.menu.MenuShowAllCustomersService;
import com.mycompany.service.menu.MenuShowAllCustomersService;
import com.mycompany.service.menu.MenuUpdateCustomerService;
import com.mycompany.service.menu.MenuUpdateCustomerService;
import com.mycompany.service.menuinter.MenuService;

public enum Menu {

    SHOW_ALL_CUSTOMER(1, "Show all customers", new MenuShowAllCustomersService()),
    REGISTER_CUSTOMER(2, "Register customer", new MenuRegisterCustomerService()),
    UPDATE_CUSTOMER(3, "Update customer", new MenuUpdateCustomerService()),
    DELETE_CUSTOMER(4, "Delete customer", new MenuDeleteCustomerService()),
    UNKNOWN(0, "Unknown", null);

    private String label;
    private MenuService service;
    private int number;

    Menu(int number, String label, MenuService service) {
        this.number = number;
        this.label = label;
        this.service = service;
    }

    public String getLabel() {
        return label;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return number + "." + label;
    }

    public void process() throws Exception {
        service.process();
        MenuUtil.selectMenu();
    }

    public static Menu find(int number) {
        Menu[] menus = Menu.values();
        for (int i = 0; i < menus.length; i++) {
            if (menus[i].getNumber() == number) {
                return menus[i];
            }
        }
        return Menu.UNKNOWN;
    }

    public static void showAllMenu() {
        Menu[] menus = Menu.values();
        for (int i = 0; i < menus.length; i++) {
            if (menus[i] != UNKNOWN) {
                System.out.println(menus[i]);
            }
        }
    }

}
