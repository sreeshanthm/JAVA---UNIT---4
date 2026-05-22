import java.util.*;
class Show {
    String movie;
    int seats;
    int price;
    Show(String movie, int seats, int price) {
        this.movie = movie;
        this.seats = seats;
        this.price = price;
    }
}
class SeatNotAvailableException extends Exception {
    SeatNotAvailableException(String msg) {
        super(msg);
    }
}
class Booking {
    HashMap<Integer, Show> shows = new HashMap<>();
     void addShow(int id, Show s) {
        if (shows.containsKey(id)) {
            System.out.println("Show ID already exists");
            return;
        }
shows.put(id, s);
        System.out.println("Show Added Successfully");
    }

    void removeShow(int id) throws Exception {
        if (!shows.containsKey(id))
            throw new Exception("Show not found");
        shows.remove(id);
        System.out.println("Show Removed Successfully");
    }
    Show getShow(int id) throws Exception {
        if (!shows.containsKey(id))
            throw new Exception("Show not found");
        return shows.get(id);
    }
    void bookTicket(int id, int seats) throws Exception {
        Show s = getShow(id);
        if (s.seats < seats)
            throw new SeatNotAvailableException("Not enough seats");
         int total = seats * s.price;
        s.seats -= seats;
System.out.println("\n Booking Confirmed!");
        System.out.println("Movie: " + s.movie);
        System.out.println("Seats Booked: " + seats);
        System.out.println("Total Price: Rs." + total);
    }
    void viewShows() {
        if (shows.isEmpty()) {
            System.out.println("No shows available");
            return;
        }
        System.out.println("\n--- Available Shows ---");
        for (int id : shows.keySet()) {
            Show s = shows.get(id);
            System.out.println("ID: " + id + " | Movie: " + s.movie +
                    " | Seats: " + s.seats + " | Price: Rs." + s.price);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Booking b = new Booking();
        b.addShow(1, new Show("Leo", 50, 150));
b.addShow(2, new Show("Jailer", 40, 120));
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 View Shows");
            System.out.println("2 Book Ticket");
            System.out.println("3 Add Show");
            System.out.println("4 Remove Show");
            System.out.println("5 Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            try {
                if (ch == 1) {
                    b.viewShows();
                }
                else if (ch == 2) {
                    System.out.print("Show ID: ");
                    int id = sc.nextInt();
                    System.out.print("Seats: ");
                    int seats = sc.nextInt();
                    b.bookTicket(id, seats);
                }
 else if (ch == 3) {
                    System.out.print("Enter Show ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Movie Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Seats: ");
                    int seats = sc.nextInt();
                    System.out.print("Enter Price: ");
                    int price = sc.nextInt();
                    b.addShow(id, new Show(name, seats, price));
                }
                else if (ch == 4) {
                    System.out.print("Enter Show ID: ");
                    int id = sc.nextInt();
                    b.removeShow(id);
                }
                else if (ch == 5) {
                    System.out.println("Program Ended");
                    break;
                }
                else {
                    System.out.println("Invalid choice");
                }
           } catch (SeatNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}