package com.studentfine;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Payment> payments = new ArrayList<>();

    static int userIdCounter = 1;
    static int studentIdCounter = 1;
    static int paymentIdCounter = 1;

    public static void main(String[] args) {

        System.out.println("Welcome to Student Fine Management System");

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: register(); break;
                case 2: login(); break;
                case 3: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
    static void register() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.print("Enter role (ADMIN/CASHIER/STUDENT): ");
        String role = sc.nextLine().toUpperCase();
        users.add(new User(userIdCounter++, username, password, role));
        if (role.equals("STUDENT")) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            students.add(new Student(studentIdCounter++, name, email));
        }
        System.out.println("Registration successful!");
    }
    static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {

                if (u.getRole().equals("ADMIN")) adminMenu();
                else if (u.getRole().equals("CASHIER")) cashierMenu();
                else studentMenu();

                return;
            }
        }
        System.out.println("Invalid credentials!");
    }
    static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Payments");
            System.out.println("2. Add Payment");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("5. Logout");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    for (Payment p : payments)
                        System.out.println(p.getPaymentId()+" | "+p.getStudentId()+" | "+p.getFineType()+" | "+p.getAmount()+" | "+p.getDate());
                    break;

                case 2: addPayment(); break;
                case 3: updatePayment(); break;
                case 4: deletePayment(); break;
                case 5: return;
            }
        }
    }
    static void cashierMenu() {
        while (true) {
            System.out.println("\n--- CASHIER MENU ---");
            System.out.println("1. Add Payment");
            System.out.println("2. Update Payment");
            System.out.println("3. Delete Payment");
            System.out.println("4. Logout");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addPayment(); break;
                case 2: updatePayment(); break;
                case 3: deletePayment(); break;
                case 4: return;
            }
        }
    }
    static void studentMenu() {
        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. View Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Logout");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    for (Student s : students)
                        System.out.println(s.getStudentId()+" | "+s.getName()+" | "+s.getEmail());
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    for (Student s : students) {
                        if (s.getStudentId() == id) {
                            System.out.print("New Name: ");
                            s.setName(sc.nextLine());
                            System.out.print("New Email: ");
                            s.setEmail(sc.nextLine());
                        }
                    }
                    break;

                case 3:
                    for (Payment p : payments)
                        System.out.println(p.getPaymentId()+" | "+p.getFineType()+" | "+p.getAmount());
                    break;

                case 4:
                    for (Student s : students)
                        System.out.println("Balance: " + s.getBalance());
                    break;

                case 5: return;
            }
        }
    }

    static void addPayment() {
        System.out.print("Enter student ID: ");
        int sid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter fine type: ");
        String fine = sc.nextLine();
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter date: ");
        String date = sc.nextLine();

        payments.add(new Payment(paymentIdCounter++, sid, fine, amt, date));

        for (Student s : students)
            if (s.getStudentId() == sid)
                s.addBalance(amt);

        System.out.println("Payment added!");
    }

    static void updatePayment() {
        System.out.print("Enter payment ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter new amount: ");
        double amt = sc.nextDouble();

        for (Payment p : payments)
            if (p.getPaymentId() == pid)
                p.setAmount(amt);

        System.out.println("Payment updated!");
    }

    static void deletePayment() {
        System.out.print("Enter payment ID: ");
        int pid = sc.nextInt();

        payments.removeIf(p -> p.getPaymentId() == pid);

        System.out.println("Payment deleted!");
    }
}