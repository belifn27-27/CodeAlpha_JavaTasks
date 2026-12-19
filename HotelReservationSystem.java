import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelReservationSystem {

    static class Room {
        int roomNumber;
        String category;
        double pricePerNight;
        boolean booked;
        String guestName;

        Room(int roomNumber, String category, double pricePerNight) {
            this.roomNumber = roomNumber;
            this.category = category;
            this.pricePerNight = pricePerNight;
            this.booked = false;
            this.guestName = "";
        }
    }

    static void showRooms(List<Room> rooms, boolean onlyAvailable) {
        System.out.println("Rooms:");
        for (Room r : rooms) {
            if (!onlyAvailable || !r.booked) {
                String status = r.booked ? "Booked by " + r.guestName : "Available";
                System.out.println("Room " + r.roomNumber + " (" + r.category + ") - $" + r.pricePerNight + "/night - " + status);
            }
        }
    }

    static Room findRoom(List<Room> rooms, int roomNumber) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber) {
                return r;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room(101, "Standard", 80.0));
        rooms.add(new Room(102, "Standard", 80.0));
        rooms.add(new Room(201, "Deluxe", 130.0));
        rooms.add(new Room(202, "Deluxe", 130.0));
        rooms.add(new Room(301, "Suite", 220.0));

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. View Available Rooms  2. Book Room  3. Cancel Booking  4. View All Bookings  5. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                showRooms(rooms, true);
            } else if (choice == 2) {
                showRooms(rooms, true);
                System.out.print("Enter room number to book: ");
                int num = scanner.nextInt();
                scanner.nextLine();

                Room room = findRoom(rooms, num);
                if (room == null) {
                    System.out.println("Room not found.");
                } else if (room.booked) {
                    System.out.println("Room already booked.");
                } else {
                    System.out.print("Enter guest name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter number of nights: ");
                    int nights = scanner.nextInt();
                    scanner.nextLine();

                    if (nights <= 0) {
                        System.out.println("Nights must be at least 1.");
                    } else {
                        room.booked = true;
                        room.guestName = name;
                        double total = room.pricePerNight * nights;
                        System.out.println("Booked Room " + room.roomNumber + " for " + name + ". Total: $" + total);
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter room number to cancel: ");
                int num = scanner.nextInt();
                scanner.nextLine();

                Room room = findRoom(rooms, num);
                if (room == null) {
                    System.out.println("Room not found.");
                } else if (!room.booked) {
                    System.out.println("Room is not booked.");
                } else {
                    System.out.println("Cancelled booking for " + room.guestName + " (Room " + room.roomNumber + ").");
                    room.booked = false;
                    room.guestName = "";
                }
            } else if (choice == 4) {
                showRooms(rooms, false);
            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
