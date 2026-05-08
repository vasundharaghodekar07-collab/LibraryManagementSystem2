package com.packages;

import java.util.Scanner;

public class Main {

    static Cart cart = new Cart();
    static User loggedInUser = null;

    // ================== UI HELPERS ==================
    public static void printLine() {
        System.out.println("==================================================");
    }

    public static void printTitle(String title) {
        printLine();
        System.out.printf("%25s%n", title);
        printLine();
    }

    public static void printOption(int number, String text) {
        System.out.printf("  %d. %s%n", number, text);
    }

    // ================== MAIN ==================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            printTitle("INVENTORY MANAGEMENT SYSTEM");

            printOption(1, "Register Admin");
            printOption(2, "Register User");
            printOption(3, "Register Customer");
            printOption(4, "Login");
            printOption(5, "Exit");

            printLine();
            System.out.print("Select Option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    printTitle("ADMIN REGISTRATION");
                    System.out.print("Username : ");
                    String auser = sc.nextLine();
                    System.out.print("Password : ");
                    String apass = sc.nextLine();
                    UserDAO.register(auser, apass, "admin");
                    break;

                case 2:
                    sc.nextLine();
                    printTitle("USER REGISTRATION");
                    System.out.print("Username : ");
                    String uuser = sc.nextLine();
                    System.out.print("Password : ");
                    String upass = sc.nextLine();
                    UserDAO.register(uuser, upass, "user");
                    break;

                case 3:
                    sc.nextLine();
                    printTitle("CUSTOMER REGISTRATION");
                    System.out.print("Username : ");
                    String cuser = sc.nextLine();
                    System.out.print("Password : ");
                    String cpass = sc.nextLine();
                    UserDAO.register(cuser, cpass, "customer");
                    break;

                case 4:
                    sc.nextLine();
                    printTitle("LOGIN");
                    System.out.print("Username : ");
                    String user = sc.nextLine();
                    System.out.print("Password : ");
                    String pass = sc.nextLine();

                    loggedInUser = UserDAO.loginUser(user, pass);

                    if (loggedInUser == null) {
                        System.out.println("❌ Invalid login!");
                    } else if (loggedInUser.getRole().equals("admin")) {
                        adminMenu(sc);
                    } else if (loggedInUser.getRole().equals("user")) {
                        userMenu(sc);
                    } else if (loggedInUser.getRole().equals("customer")) {
                        customerMenu(sc);
                    }
                    break;

                case 5:
                    printTitle("THANK YOU!");
                    System.exit(0);
            }
        }
    }

    // ================== ADMIN MENU ==================
    public static void adminMenu(Scanner sc) {

        while (true) {

            printTitle("ADMIN PANEL");

            printOption(1, "Add Product");
            printOption(2, "View Products");
            printOption(3, "Stock Report");
            printOption(4, "Sales Report");
            printOption(5, "Logout");

            printLine();
            System.out.print("Select Option: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    printTitle("ADD PRODUCT");
                    System.out.print("Product Name : ");
                    String name = sc.nextLine();
                    System.out.print("Quantity     : ");
                    int qty = sc.nextInt();
                    System.out.print("Price        : ");
                    double price = sc.nextDouble();
                    ProductDAO.addProduct(name, qty, price);
                    break;

                case 2:
                    printTitle("PRODUCT LIST");
                    ProductDAO.viewProducts();
                    break;

                case 3:
                    printTitle("STOCK REPORT");
                    ReportDAO.stockReport();
                    break;

                case 4:
                    printTitle("SALES REPORT");
                    ReportDAO.salesReport();
                    break;

                case 5:
                    return;
            }
        }
    }

    // ================== USER MENU ==================
    public static void userMenu(Scanner sc) {

        while (true) {

            printTitle("USER PANEL");

            printOption(1, "Add Product");
            printOption(2, "View Products");
            printOption(3, "Generate Bill");
            printOption(4, "Logout");

            printLine();
            System.out.print("Select Option: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    printTitle("ADD PRODUCT");
                    System.out.print("Product Name : ");
                    String name = sc.nextLine();
                    System.out.print("Quantity     : ");
                    int qty = sc.nextInt();
                    System.out.print("Price        : ");
                    double price = sc.nextDouble();
                    ProductDAO.addProduct(name, qty, price);
                    break;

                case 2:
                    printTitle("PRODUCT LIST");
                    ProductDAO.viewProducts();
                    break;

                case 3:
                    OrderDAO.createOrder();
                    break;

                case 4:
                    return;
            }
        }
    }

    // ================== CUSTOMER MENU ==================
    public static void customerMenu(Scanner sc) {

        while (true) {

            printTitle("CUSTOMER PANEL");

            printOption(1, "View Products");
            printOption(2, "Add To Cart");
            printOption(3, "View Cart");
            printOption(4, "Checkout");
            printOption(5, "Logout");

            printLine();
            System.out.print("Select Option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    printTitle("PRODUCT LIST");
                    ProductDAO.viewProducts();
                    break;

                case 2:
                    System.out.print("Enter Product ID : ");
                    int pid = sc.nextInt();
                    Product p = ProductDAO.getProductById(pid);

                    if (p != null) {
                        System.out.print("Enter Quantity   : ");
                        int qty = sc.nextInt();

                        if (qty <= p.getQuantity()) {
                            cart.addItem(new CartItem(
                                    p.getId(),
                                    p.getName(),
                                    qty,
                                    p.getPrice()
                            ));
                            System.out.println("✅ Added to cart!");
                        } else {
                            System.out.println("❌ Not enough stock!");
                        }
                    } else {
                        System.out.println("❌ Product not found!");
                    }
                    break;

                case 3:
                    printTitle("YOUR CART");
                    cart.showCart();
                    break;

                case 4:
                    printTitle("CHECKOUT");
                    cart.showCart();

                    System.out.println("Payment Mode:");
                    printOption(1, "Cash");
                    printOption(2, "Cashless");

                    int pay = sc.nextInt();
                    String paymentMode = (pay == 1) ? "Cash" : "Cashless";

                    Order order = new Order(
                            0,
                            loggedInUser.getId(),
                            cart.getItems(),
                            cart.getGrandTotal(),
                            paymentMode
                    );

                    OrderDAO.placeOrder(order);
                    cart.clearCart();
                    break;

                case 5:
                    return;
            }
        }
    }
}
