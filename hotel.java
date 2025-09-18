import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;
import java.util.UUID;

class hotelbookingb {
    private static final int NUM_ROOMS = 10;
    private static boolean[] roomsAvailable = new boolean[NUM_ROOMS];
    private static String[] guestNames = new String[NUM_ROOMS];
    private static LocalDate[] arrivalDates = new LocalDate[NUM_ROOMS];
    private static LocalDate[] departureDates = new LocalDate[NUM_ROOMS];
    private static String[] pnrNumbers = new String[NUM_ROOMS];
    private static String[] aadharNumbers = new String[NUM_ROOMS];
    private static int[] guestCounts = new int[NUM_ROOMS];
    private static Scanner scanner = new Scanner(System.in);
    static int[] additionalCharges=new int[10];
    static int roomnumber;
    public static void main(String[] args) {
        for (int i = 0; i < NUM_ROOMS; i++) {
            roomsAvailable[i] = true;
            guestNames[i] = "";
        }
        while (true) {
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Welcome to hotel Grand Regency!!!");
            System.out.println("Press 1 for online services of our hotel's official website.");
            System.out.println("Press 2 for services available at our hotel's reception.");
            System.out.println("Press 3 for exit");
            int m = scanner.nextInt();
            scanner.nextLine();
            switch (m) {
                case 1:
                    bookRoomOnline();
                    break;
                case 2:
                    bookRoomOffline();
                    break;
                case 3:
                    System.out.println("Thank you for visiting!");
                    return;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }
    
    private static void bookRoomOnline() {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("Welcome to the hotel Regency Lagoon's official website!");
        System.out.println("We have the following online services:");
        System.out.println("1. Check room availability");
        System.out.println("2. Advance room booking");
        System.out.println("3. Cancel room booking");
        System.out.println("4. View all bookings made");
        System.out.println("5. Hotel Amenities");
        System.out.println("6. Dining Menu");
        System.out.println("7. Exit");
        System.out.println("Enter your choice (1-7):");
        int p = scanner.nextInt();
        scanner.nextLine();
        switch (p) {
            case 1:
                checkRoomAvailability();
                break;
            case 2:
                bookRoom();
                break;
            case 3:
                cancelBooking();
                break;
            case 4:
                viewAllBookings();
                break;
            case 5:
                showAmenities();
                break;
            case 6:
                showDiningMenu();
                break;
            case 7:
                System.out.println("Thank you for visiting us!");
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }

    private static void bookRoomOffline() {
        System.out.println("------------------------------------------------------------------------------------------------------------");
        System.out.println("Welcome to the Hotel Grand Regency's reception!");
        System.out.println("We have the following services available :");
        System.out.println("1. Check in");
        System.out.println("2. Access hotel's amenities");
        System.out.println("3. Access hotel's dining services");
        System.out.println("4. Check out");
        System.out.println("5. Exit");
        System.out.println("Enter your choice (1-5):");
        int p = scanner.nextInt();
        scanner.nextLine();
        switch (p) {
            case 1:
                checkin();
                break;
            case 2:
                AccessAmenities();
                break;
            case 3:
                AccessDiningMenu();
                break;
            case 4:
                checkout();
                break;
            case 5:
                System.out.println("Thank you for visiting us!");
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }

    public static void checkin(){
        System.out.println("Welcome to Hotel Grand Regency Check-In!");
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your Aadhar number: ");
        String aadhar = scanner.nextLine();
        
        System.out.print("Enter your booking PNR: ");
        String pnr = scanner.nextLine();
        
        boolean bookingFound = false;
        int flag = 0;
        for (int i = 0; i < NUM_ROOMS; i++) {
            
            if (pnrNumbers[i] != null && pnrNumbers[i].equals(pnr) &&
                guestNames[i].equalsIgnoreCase(name) && aadharNumbers[i].equals(aadhar)) {
                
                bookingFound = true;
                
                if (flag == 0) {
                    System.out.println("Check-in successful for Room " + (i + 1) + ". Welcome, " + name + "!");
                    flag =1;
                } else {
                    System.out.println("Room " + (i + 1) + " is already checked in.");
                }
                break;
            }
        }
    
        if (!bookingFound) {
            System.out.println("No booking found with the provided details. Please check your PNR, name, and Aadhar.");
        }
    }

   public static void checkout() {
    System.out.println("Enter your details to checkout from Hotel Grand Regency: ");
    
    System.out.print("Enter your name: ");
    String name = scanner.nextLine();
    
    System.out.print("Enter your Aadhar number: ");
    String aadhar = scanner.nextLine();
    
    System.out.print("Enter your booking PNR: ");
    String pnr = scanner.nextLine();
    
    boolean bookingFound = false;
    
    for (int i = 0; i < NUM_ROOMS; i++) {
        // Check for matching PNR, name, and Aadhar
        if (pnrNumbers[i] != null && pnrNumbers[i].equals(pnr) &&
            guestNames[i].equalsIgnoreCase(name) && aadharNumbers[i].equals(aadhar)) {
                
            bookingFound = true;
            // Call payment method and pass the room number (i + 1 for 1-based index)
            paymentMethod(i + 1); // room numbers are typically 1-based for user interaction
            
            // Check if room is not already checked out
            if (!roomsAvailable[i]) {
                roomsAvailable[i] = true;
                guestNames[i] = "";
                arrivalDates[i] = null;
                departureDates[i] = null;
                System.out.println("\nCheck-out successful for Room " + (i + 1) + ". Thank you for visiting us, " + name + "!");
            } else {
                System.out.println("Room " + (i + 1) + " is already checked out.");
            }
            break; 
        }
    }

    if (!bookingFound) {
        System.out.println("No booking found with the provided details. Please check your PNR, name, and Aadhar.");
    }
}

// Payment method as provided, unchanged
private static void paymentMethod(int roomNumber) {
    // Validate the room number
    if (roomNumber < 1 || roomNumber > NUM_ROOMS || roomsAvailable[roomNumber - 1]) {
        System.out.println("Invalid room number or the room is not currently occupied.");
        return;
    }

    // Calculate room costs
    double roomRate = getRoomRate(roomNumber);
    LocalDate arrivalDate = arrivalDates[roomNumber - 1];
    LocalDate departureDate = departureDates[roomNumber - 1];

    // Calculate the number of days stayed
    int daysStayed = (int) ChronoUnit.DAYS.between(arrivalDate, departureDate);
    double totalRoomCost = roomRate * daysStayed;

    // Total charges including additional charges
    double totalCharges = totalRoomCost + additionalCharges[roomNumber - 1];

    // Display payment details
    System.out.println("Payment Details:");
    System.out.println("Room Rental Cost: " + totalRoomCost + " INR");
    System.out.println("Additional Charges (Amenities & Dining): " + additionalCharges[roomNumber - 1] + " INR");
    System.out.println("Total Amount Due: " + totalCharges + " INR");

    // Choose a payment method
    System.out.println("\nChoose a payment method:");
    System.out.println("1. Credit Card");
    System.out.println("2. Debit Card");
    System.out.println("3. Net Banking");
    System.out.println("4. Cash");
    
    int paymentChoice = scanner.nextInt();
    scanner.nextLine(); 

    switch (paymentChoice) {
        case 1:case 2:
              System.out.print("Enter Card Number: ");
            String cardNumber = scanner.nextLine();
            System.out.print("Enter CVV: ");
            String cvv = scanner.nextLine();
            System.out.println("Processing payment via " + (paymentChoice == 1 ? "Credit Card" : "Debit Card")); 
            break;
       
        case 3:
            System.out.println("Processing payment via Net Banking...");
            break;
        case 4:
            System.out.println("Processing cash payment...");
            break;
        default:
            System.out.println("Invalid payment choice. Please try again.");
            return;
    }

    System.out.println("Payment successful. Thank you for staying with us!");
    
    // Reset charges and free the room after successful payment
    additionalCharges[roomNumber - 1] = 0;
    roomsAvailable[roomNumber - 1] = true;
    guestNames[roomNumber - 1] = "";
    arrivalDates[roomNumber - 1] = null;
    departureDates[roomNumber - 1] = null;
    pnrNumbers[roomNumber - 1] = null;
    aadharNumbers[roomNumber - 1] = null;
    guestCounts[roomNumber - 1] = 0;
}


private static void cancelBooking() {
    System.out.print("Enter the room number you want to cancel (1-" + NUM_ROOMS + "): ");
    int roomNumber = scanner.nextInt();
    scanner.nextLine();

    if (roomNumber < 1 || roomNumber > NUM_ROOMS) {
        System.out.println("Invalid room number. Please try again.");
        return;
    }
    if (roomsAvailable[roomNumber - 1]) {
        System.out.println("Room " + roomNumber + " is not currently booked.");
        return;
    }
    roomsAvailable[roomNumber - 1] = true;
    guestNames[roomNumber - 1] = "";
    arrivalDates[roomNumber - 1] = null;
    departureDates[roomNumber - 1] = null;
    System.out.println("Booking for room " + roomNumber + " cancelled.");
}

private static void viewAllBookings() {
    System.out.println("\nCurrent bookings:");
    boolean allRoomsAvailable = true;
    for (int i = 0; i < NUM_ROOMS; i++) {
        if (!roomsAvailable[i]) {
            System.out.println("Room " + (i + 1) + ": " + guestNames[i] + ", Arrival Date: " + arrivalDates[i]
                    + ", Departure Date: " + departureDates[i]);
            allRoomsAvailable = false;
        }
    }
    if (allRoomsAvailable) {
        System.out.println("No rooms are currently booked.");
    }
}

    private static void showAmenities() {
        System.out.println("\nOur hotel offers the following amenities:");
        System.out.println("1. Wi-Fi - Free");
        System.out.println("2. Swimming pool");
        System.out.println("3. Gym and spa");
        System.out.println("4. 24-hour room service");
        System.out.println("5. Airport shuttle service");
        System.out.println("6. Complimentary breakfast");
    }

    private static void AccessAmenities() {
        System.out.println("\nOur hotel offers the following amenities:");
        System.out.println("1. Wi-Fi - Free");
        System.out.println("2. Swimming pool - 100 INR/session");
        System.out.println("3. Gym and spa - 300 INR/hr for Gym, 2000 INR/hr for Spa");
        System.out.println("4. 24-hour room service - Complimentary for single service/day, 150 INR/additional service");
        System.out.println("5. Airport shuttle service - 3000 INR/ride");
        System.out.println("6. Complimentary breakfast");
        System.out.println("7. Exit");
        System.out.print("\nEnter your choice: ");
        int choice = scanner.nextInt();

        int roomNumber = 0;
        if (choice != 1 && choice != 7 && choice != 6) { // If a chargeable amenity is chosen
            System.out.print("Enter your room number: ");
            roomNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        }

        switch (choice) {
            case 1:
                System.out.print("Enter your room number: ");
                int wifiRoomNumber = scanner.nextInt();
                if (wifiRoomNumber > 0 && wifiRoomNumber <= 4) {
                    System.out.println("Wi-Fi Password: regencyluxury1234");
                } else if (wifiRoomNumber > 4 && wifiRoomNumber <= 6) {
                    System.out.println("Wi-Fi Password: regencysemiluxury56");
                } else if (wifiRoomNumber > 6 && wifiRoomNumber <= 10) {
                    System.out.println("Wi-Fi Password: regencynonluxury78910");
                } else {
                    System.out.println("Enter a valid room number");
                }
                break;

            case 2:
                additionalCharges[roomNumber - 1] += 100;
                System.out.println("Please consider the following rules and regulations to access our pool:");
                System.out.println("~ Pool timings are 7 a.m. to 8 p.m.");
                System.out.println("~ It is mandatory to wear a swimming costume.");
                System.out.println("~ No food or drinks are allowed inside the pool.");
                System.out.println("~ It is mandatory to maintain the pool's hygiene.");
                System.out.println("~ No diving is allowed into the pool.");
                System.out.println("Pool access charge of 100 INR has been added to your bill.");
                break;

            case 3:
                System.out.println("Gym and Spa services are available by dialing number 1053.");
                System.out.println("Timings: 7 a.m. to 11 p.m.");
                System.out.println("Charges: 300 INR/hr for Gym and 2000 INR/hr for Spa.");
                System.out.print("Would you like to use the gym or spa (Enter 1 for Gym, 2 for Spa, 3 to skip): ");
                int serviceChoice = scanner.nextInt();
                if (serviceChoice == 1) {
                    additionalCharges[roomNumber - 1] += 300;
                    System.out.println("Gym service charge of 300 INR/hr has been added to your bill.");
                } else if (serviceChoice == 2) {
                    additionalCharges[roomNumber - 1] += 2000;
                    System.out.println("Spa service charge of 2000 INR/hr has been added to your bill.");
                } else {
                    System.out.println("No additional charges.");
                }
                break;

            case 4:
                System.out.println("Room service is available 24/7 and is complimentary for a single service/day.");
                System.out.print("Would you like additional service today (Enter Y for Yes, N for No): ");
                char roomServiceChoice = scanner.next().toUpperCase().charAt(0);
                if (roomServiceChoice == 'Y') {
                    additionalCharges[roomNumber - 1] += 150;
                    System.out.println("Additional room service charge of 150 INR has been added to your bill.");
                } else {
                    System.out.println("No additional charges for room service.");
                }
                break;

            case 5:
                additionalCharges[roomNumber - 1] += 3000;
                System.out.println("Airport shuttle service charge of 3000 INR has been added to your bill.");
                break;

            case 6:
                System.out.println("Breakfast is complimentary from our side.");
                System.out.println("Breakfast timings: 7 a.m. - 10 a.m.");
                break;

            case 7:
                System.out.println("Thank you for visiting us!");
                break;

            default:
                System.out.println("Invalid choice!");
                break;
        }
    }


    private static void showDiningMenu() {
        System.out.println("\nDining Menu:");
        System.out.println("1. Continental breakfast");
        System.out.println("2. Lunch buffet");
        System.out.println("3. Dinner buffet");
        System.out.println("4. Room service available 24/7");
    }

    private static void AccessDiningMenu() {
        System.out.println("\nDining Menu:");
        System.out.println("1. Continental breakfast - 200 INR/day");
        System.out.println("2. Lunch buffet - 320 INR/day");
        System.out.println("3. Dinner buffet - 500 INR/day");
        System.out.println("4. Room service available 24/7 - Complimentary");
        System.out.println("5. Exit");
        System.out.print("\nEnter your choice: ");

        int choice = scanner.nextInt();
        int roomNumber;

        switch (choice) {
            case 1:
                System.out.print("Enter your room number: ");
                roomNumber = scanner.nextInt();
                additionalCharges[roomNumber - 1] += 200;
                System.out.println("Continental breakfast charge of 200 INR has been added to your bill.");
                break;

            case 2:
                System.out.print("Enter your room number: ");
                roomNumber = scanner.nextInt();
                additionalCharges[roomNumber - 1] += 320;
                System.out.println("Lunch buffet charge of 320 INR has been added to your bill.");
                break;

            case 3:
                System.out.print("Enter your room number: ");
                roomNumber = scanner.nextInt();
                additionalCharges[roomNumber - 1] += 500;
                System.out.println("Dinner buffet charge of 500 INR has been added to your bill.");
                break;

            case 4:
                System.out.println("Room service is complimentary 24/7 with no additional charge.");
                break;

            case 5:
                System.out.println("Thank you for checking our dining options!");
                break;

            default:
                System.out.println("Invalid choice! Please select a valid option.");
                break;
        }
    }


    private static void checkRoomAvailability() {
        System.out.println("\nRoom availability:");
        for (int i = 0; i < NUM_ROOMS; i++) {
            System.out.println("Room " + (i + 1) + ": " + (roomsAvailable[i] ? "Available" : "Occupied"));
        }
    }

    private static void bookRoom() {
        System.out.println("*~*~*~*~*~*~*~*~*~~*");
        System.out.println("We have total 10 rooms classified as:");
        System.out.println("Room (1-4): AC Room, Luxury - 6000 INR/night");
        System.out.println("Room (5-6): Non-AC Room, Luxury - 5000 INR/night");
        System.out.println("Room (7-8): AC Room, Standard - 4500 INR/night");
        System.out.println("Room (9-10): Non-AC Room, Standard - 4000 INR/night");
        System.out.println("*~*~*~*~*~*~*~*~*~~*");

        System.out.print("Enter the room number you want to book (1-" + NUM_ROOMS + "): ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine();

        if (roomNumber < 1 || roomNumber > NUM_ROOMS || !roomsAvailable[roomNumber - 1]) {
            System.out.println("Invalid or unavailable room. Please try again.");
            return;
        }

        System.out.print("Enter guest name: ");
        String guestName = scanner.nextLine();
        System.out.print("Enter guest Aadhar number: ");
        String aadhar = scanner.nextLine();
        System.out.print("Enter the number of guests: ");
        int guestCount = scanner.nextInt();
        scanner.nextLine(); 

        LocalDate arrivalDate = getValidDate("arrival");
        LocalDate departureDate = getValidDate("departure");
        int numDays = (int) ChronoUnit.DAYS.between(arrivalDate, departureDate);
        double roomCost = numDays * getRoomRate(roomNumber);
        
        String pnr = generatePNR();
        System.out.println("Unique PNR generated for your booking: " + pnr);
        
        System.out.println("Total cost for room " + roomNumber + " for " + numDays + " days is: " + roomCost + " INR.");
        System.out.print("Confirm booking? (Y/N): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            roomsAvailable[roomNumber - 1] = false;
            guestNames[roomNumber - 1] = guestName;
            arrivalDates[roomNumber - 1] = arrivalDate;
            departureDates[roomNumber - 1] = departureDate;
            pnrNumbers[roomNumber - 1] = pnr;
            aadharNumbers[roomNumber - 1] = aadhar;
            guestCounts[roomNumber - 1] = guestCount;
            System.out.println("Room " + roomNumber + " booked for " + guestName + ".");
        } else {
            System.out.println("Booking cancelled.");
        }
    }

    private static LocalDate getValidDate(String type) {
        LocalDate date = null;
        while (date == null) {
            System.out.print("Enter " + type + " date (YYYY-MM-DD): ");
            String dateInput = scanner.nextLine();
            try {
                date = LocalDate.parse(dateInput, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        return date;
    }

    private static double getRoomRate(int roomNumber) {
        switch (roomNumber) {
            case 1: case 2: case 3: case 4:
                return 6000.0;
            case 5: case 6:
                return 5000.0;
            case 7: case 8:
                return 4500.0;
            case 9: case 10:
                return 4000.0;
            default:
                return 0.0;
        }
    }

    private static String generatePNR() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
}