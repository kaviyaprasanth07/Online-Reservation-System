import java.util.*;

class Reservation {
    String name;
    int age;
    int trainNumber;
    String trainName;
    String classType;
    String date;
    String from;
    String to;

    public Reservation(String name, int age, int trainNumber, String trainName,
                       String classType, String date, String from, String to) {
        this.name = name;
        this.age = age;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    public void display() {
        System.out.println("\n--- Ticket Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Train Name: " + trainName);
        System.out.println("Class: " + classType);
        System.out.println("Date: " + date);
        System.out.println("From: " + from);
        System.out.println("To: " + to);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Reservation> database = new HashMap<>();
    static Random rand = new Random();

    // 🔐 Login
    static boolean login() {
        String username = "kaviya";
        String password = "07077";

        System.out.println("===== LOGIN =====");
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful!\n");
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            return false;
        }
    }

    // 🎫 Reservation
    static void reserveTicket() {
        System.out.println("\n===== RESERVATION =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Train Number: ");
        int trainNo = Integer.parseInt(sc.nextLine());

        String trainName = getTrainName(trainNo);
        System.out.println("Train Name: " + trainName);

        System.out.print("Enter Class (Sleeper/AC/General): ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        int pnr = 10000 + rand.nextInt(90000); // 5-digit PNR

        Reservation r = new Reservation(name, age, trainNo, trainName, classType, date, from, to);
        database.put(pnr, r);

        System.out.println("\nReservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
    }

    // 🚆 Train Name Auto-fill
    static String getTrainName(int trainNo) {
        if (trainNo == 101) return "Chennai Express";
        if (trainNo == 102) return "Madurai Express";
        if (trainNo == 103) return "Coimbatore Express";
        return "Unknown Train";
    }

    // ❌ Cancellation (FIXED)
    static void cancelTicket() {
        System.out.println("\n===== CANCELLATION =====");

        System.out.print("Enter PNR Number: ");
        int pnr = Integer.parseInt(sc.nextLine());  // ✅ FIX

        if (database.containsKey(pnr)) {
            Reservation r = database.get(pnr);
            r.display();

            System.out.print("\nConfirm Cancellation (yes/no): ");
            String choice = sc.nextLine();  // ✅ Will NOT skip now

            if (choice.equalsIgnoreCase("yes")) {
                database.remove(pnr);
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("PNR Not Found!");
        }
    }

    // 📌 Main Method
    public static void main(String[] args) {

        if (!login()) {
            return;
        }

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine()); // ✅ FIX

            switch (choice) {
                case 1:
                    reserveTicket();
                    break;
                case 2:
                    cancelTicket();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}