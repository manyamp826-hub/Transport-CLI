// =======================
// FILE : Main.java
// =======================

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentModule sm = new StudentModule();
        RouteModule rm = new RouteModule();
        PassModule pm = new PassModule();

        while (true) {

            System.out.println("\n========== TRANSPORT TRACK CLI ==========");
            System.out.println("1. Register Student");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.println("=========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sm.registerStudent();
                    break;

                case 2:

                    int studentId = sm.loginStudent();

                    if (studentId != -1) {

                        while (true) {

                            System.out.println("\n========== STUDENT MENU ==========");
                            System.out.println("1. View My Pass");
                            System.out.println("2. Check Expiry Status");
                            System.out.println("3. Logout");
                            System.out.print("Enter Choice : ");

                            int ch = sc.nextInt();

                            switch (ch) {

                                case 1:
                                    pm.viewMyPass(studentId);
                                    break;

                                case 2:
                                    pm.checkExpiryStatus(studentId);
                                    break;

                                case 3:
                                    System.out.println("Logout Successful");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                            if (ch == 3) {
                                break;
                            }
                        }
                    }

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Admin Username : ");
                    String user = sc.nextLine();

                    System.out.print("Enter Admin Password : ");
                    String pass = sc.nextLine();

                    if (user.equals("admin") && pass.equals("admin123")) {

                        System.out.println("Admin Login Successful");

                        while (true) {

                            System.out.println("\n========== ADMIN MENU ==========");
                            System.out.println("1. Add Route");
                            System.out.println("2. View Routes");
                            System.out.println("3. Issue Pass");
                            System.out.println("4. Renew Pass");
                            System.out.println("5. View Expired Passes");
                            System.out.println("6. Logout");

                            System.out.print("Enter Choice : ");

                            int adminChoice = sc.nextInt();

                            switch (adminChoice) {

                                case 1:
                                    rm.addRoute();
                                    break;

                                case 2:
                                    rm.viewRoutes();
                                    break;

                                case 3:
                                    pm.issuePass();
                                    break;

                                case 4:
                                    pm.renewPass();
                                    break;

                                case 5:
                                    pm.viewExpiredPasses();
                                    break;

                                case 6:
                                    System.out.println("Admin Logout Successful");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                            if (adminChoice == 6) {
                                break;
                            }
                        }

                    } else {

                        System.out.println("Invalid Admin Login");
                    }

                    break;

                case 4:

                    System.out.println("Thank You");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}