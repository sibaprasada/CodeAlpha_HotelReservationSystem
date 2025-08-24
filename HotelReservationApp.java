import java.util.*;

// ===== Room Class =====
class Room {
    String roomId;
    String category;
    double price;
    boolean booked;

    public Room(String roomId, String category, double price) {
        this.roomId = roomId;
        this.category = category;
        this.price = price;
        this.booked = false;
    }

    public String toString() {
        return roomId + " | " + category + " | ₹" + price + " | " + (booked ? "Booked" : "Available");
    }
}

// ===== Reservation Class =====
class Reservation {
    String resId;
    String customerName;
    String phone;
    String roomId;
    Date checkIn;
    Date checkOut;
    double amount;
    boolean paid;

    public Reservation(String resId, String customerName, String phone,
                       String roomId, Date checkIn, Date checkOut, double amount) {
        this.resId = resId;
        this.customerName = customerName;
        this.phone = phone;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.amount = amount;
        this.paid = false;
    }

    public String toString() {
        return "Reservation ID: " + resId +
               "\nCustomer: " + customerName +
               "\nPhone: " + phone +
               "\nRoom: " + roomId +
               "\nCheck-In: " + checkIn +
               "\nCheck-Out: " + checkOut +
               "\nAmount: ₹" + amount +
               "\nPaid: " + (paid ? "Yes" : "No");
    }
}

// ===== Main Hotel System =====
class HotelSystem {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public HotelSystem() {
        // Generate 50 Rooms

        // 20 Standard Rooms (101-120)
        for (int i = 101; i <= 120; i++) {
            rooms.add(new Room(String.valueOf(i), "Standard", 2000));
        }

        // 15 Deluxe Rooms (201-215)
        for (int i = 201; i <= 215; i++) {
            rooms.add(new Room(String.valueOf(i), "Deluxe", 3500));
        }

        // 15 Suite Rooms (301-315)
        for (int i = 301; i <= 315; i++) {
            rooms.add(new Room(String.valueOf(i), "Suite", 6000));
        }
    }

    // Display available rooms
    public void showAvailableRooms() {
        System.out.println("\n---- Available Rooms ----");
        for (Room r : rooms) {
            if (!r.booked) {
                System.out.println(r);
            }
        }
    }

    // Book Room
    public void bookRoom() {
        showAvailableRooms();
        System.out.print("Enter Room ID to book: ");
        String rid = sc.nextLine();

        Room selected = null;
        for (Room r : rooms) {
            if (r.roomId.equals(rid) && !r.booked) {
                selected = r;
                break;
            }
        }

        if (selected == null) {
            System.out.println("❌ Invalid or already booked room!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        Date checkIn = new Date();
        Date checkOut = new Date(checkIn.getTime() + 2 * 24 * 60 * 60 * 1000); // +2 days

        String resId = "RES" + (reservations.size() + 1);
        Reservation res = new Reservation(resId, name, phone, rid, checkIn, checkOut, selected.price);
        reservations.add(res);
        selected.booked = true;

        System.out.println("✅ Room booked successfully!");
        System.out.println(res);

        simulatePayment(res);
    }

    // Payment Simulation
    public void simulatePayment(Reservation res) {
        System.out.println("\n--- Payment Simulation ---");
        System.out.println("Total Amount: ₹" + res.amount);
        System.out.print("Pay now? (y/n): ");
        String opt = sc.nextLine();
        if (opt.equalsIgnoreCase("y")) {
            res.paid = true;
            System.out.println("✅ Payment successful!");
        } else {
            System.out.println("❌ Payment pending!");
        }
    }

    // Cancel Reservation
    public void cancelReservation() {
        System.out.print("Enter Reservation ID to cancel: ");
        String id = sc.nextLine();

        Reservation found = null;
        for (Reservation r : reservations) {
            if (r.resId.equals(id)) {
                found = r;
                break;
            }
        }

        if (found == null) {
            System.out.println("❌ Reservation not found!");
            return;
        }

        for (Room room : rooms) {
            if (room.roomId.equals(found.roomId)) {
                room.booked = false;
                break;
            }
        }

        reservations.remove(found);
        System.out.println("✅ Reservation cancelled successfully!");
    }

    // View Reservation
    public void viewReservation() {
        System.out.print("Enter Reservation ID: ");
        String id = sc.nextLine();
        for (Reservation r : reservations) {
            if (r.resId.equals(id)) {
                System.out.println(r);
                return;
            }
        }
        System.out.println("❌ Reservation not found!");
    }

    // Main Menu
    public void menu() {
        while (true) {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservation");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1: showAvailableRooms(); break;
                case 2: bookRoom(); break;
                case 3: cancelReservation(); break;
                case 4: viewReservation(); break;
                case 5: System.out.println("Goodbye!"); return;
                default: System.out.println("❌ Invalid choice!");
            }
        }
    }
}

// ===== Main Class =====
public class HotelReservationApp {
    public static void main(String[] args) {
        HotelSystem hs = new HotelSystem();
        hs.menu();
    }
}
