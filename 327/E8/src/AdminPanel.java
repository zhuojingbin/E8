import java.util.*;

public class AdminPanel {
    private ArrayList<RegisteredUsers> registeredUsersList;

    public AdminPanel() {
        this.registeredUsersList = new ArrayList<>();
    }

    public void userManagementOptions() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Welcome to E-Ryder Administrator Panel.");
            System.out.println("What do you want to do?");
            System.out.println("1. Add New Users");
            System.out.println("2. View Registered Users");
            System.out.println("3. Remove Registered Users");
            System.out.println("4. Update Registered Users");
            System.out.println("5. EXIT");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addNewUsers();
                    break;
                case "2":
                    viewRegisteredUsers();
                    break;
                case "3":
                    removeRegisteredUsers();
                    break;
                case "4":
                    updateRegisteredUsers();
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                case "6":
                    System.out.println("Demo the Bike Rental System");
                    BikeRental bikeRental = new BikeRental();
                    bikeRental.simulateApplicationInput();
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            scanner.close();
        }
    }

    private void addNewUsers() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many users would you like to add? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Adding User #" + (i + 1) + " ---");

            System.out.print("Full Name: ");
            String fullName = scanner.nextLine().trim();

            System.out.print("Email Address: ");
            String emailAddress = scanner.nextLine().trim();

            System.out.print("Date of Birth (YYYY-MM-DD): ");
            String dateOfBirth = scanner.nextLine().trim();

            System.out.print("Card Number: ");
            long cardNumber = Long.parseLong(scanner.nextLine().trim());

            System.out.print("Card Expiry Date (MM/YY): ");
            String cardExpiryDate = scanner.nextLine().trim();

            System.out.print("Card Provider (e.g., VISA): ");
            String cardProvider = scanner.nextLine().trim();

            System.out.print("CVV: ");
            int cvv = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("User Type (e.g., VIP User): ");
            String userType = scanner.nextLine().trim();

            String[] lastThreeTrips = new String[3];
            for (int j = 0; j < 3; j++) {
                System.out.println("\nTrip #" + (j + 1) + ":");
                System.out.print("Date (YYYY-MM-DD): ");
                String tripDate = scanner.nextLine().trim();

                System.out.print("Source and Destination (e.g., Source: NJIT Gate 5, Destination: Wending Square): ");
                String sourceDest = scanner.nextLine().trim();

                System.out.print("Fare (€): ");
                String fare = scanner.nextLine().trim();

                System.out.print("Feedback (or press ENTER for none): ");
                String feedback = scanner.nextLine().trim();

                StringBuilder tripSB = new StringBuilder();
                tripSB.append("Date: ").append(tripDate)
                      .append(", Source: ").append(sourceDest)
                      .append(", Fare (€): ").append(fare);
                if (!feedback.isEmpty()) {
                    tripSB.append(", Feedback: ").append(feedback);
                }
                lastThreeTrips[j] = tripSB.toString();
            }

            RegisteredUsers user = new RegisteredUsers(
                    fullName, emailAddress, dateOfBirth,
                    cardNumber, cardExpiryDate, cardProvider,
                    cvv, userType, lastThreeTrips
            );
            registeredUsersList.add(user);
            System.out.println("✓ User added successfully.\n");
        }
        scanner.close();
    }

    private void viewRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to display");
            return;
        }
        System.out.println("\n=== Registered Users List ===");
        int index = 1;
        for (RegisteredUsers user : registeredUsersList) {
            System.out.println("\n[" + index + "]");
            System.out.println(user); 
            index++;
        }
        System.out.println("==============================\n");
    }

    private void removeRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to remove");
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter email address of user to remove: ");
        String emailToRemove = scanner.nextLine().trim();

        boolean found = false;
        Iterator<RegisteredUsers> iterator = registeredUsersList.iterator();
        while (iterator.hasNext()) {
            RegisteredUsers user = iterator.next();
            if (user.getEmailAddress().equals(emailToRemove)) {
                iterator.remove();
                System.out.println("✓ User with email '" + emailToRemove + "' removed.");
                found = true;
                break;
            }
        }
        scanner.close();
        if (!found) {
            System.out.println("No user found with this email address");
        }
    }

    private void updateRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to update");
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter email address of user to update: ");
        String emailToUpdate = scanner.nextLine().trim();

        RegisteredUsers targetUser = null;
        for (RegisteredUsers user : registeredUsersList) {
            if (user.getEmailAddress().equals(emailToUpdate)) {
                targetUser = user;
                break;
            }
            scanner.close();
        }

        if (targetUser == null) {
            System.out.println("No user found with this email address");
            return;
        }

        System.out.println("\n--- Updating User: " + targetUser.getFullName() + " ---");
        System.out.print("Type new full name (Press ENTER for no change): ");
        String fullName = scanner.nextLine().trim();
        if (!fullName.isEmpty()) targetUser.setFullName(fullName);

        System.out.print("Type new email address (Press ENTER for no change): ");
        String email = scanner.nextLine().trim();
        if (!email.isEmpty()) targetUser.setEmailAddress(email);

        System.out.print("Type new date of birth (YYYY-MM-DD) (Press ENTER for no change): ");
        String dob = scanner.nextLine().trim();
        if (!dob.isEmpty()) targetUser.setDateOfBirth(dob);

        System.out.print("Type new card number (enter 0 for no change): ");
        String cardNumStr = scanner.nextLine().trim();
        if (!cardNumStr.equals("0")) {
            targetUser.setCardNumber(Long.parseLong(cardNumStr));
        }

        System.out.print("Type new card expiry date (MM/YY) (Press ENTER for no change): ");
        String expiry = scanner.nextLine().trim();
        if (!expiry.isEmpty()) targetUser.setCardExpiryDate(expiry);

        System.out.print("Type new card provider (e.g., VISA) (Press ENTER for no change): ");
        String provider = scanner.nextLine().trim();
        if (!provider.isEmpty()) targetUser.setCardProvider(provider);

        System.out.print("Type new CVV (enter 0 for no change): ");
        String cvvStr = scanner.nextLine().trim();
        if (!cvvStr.equals("0")) {
            targetUser.setCvv(Integer.parseInt(cvvStr));
        }

        System.out.print("Type new user type (e.g., VIP User) (Press ENTER for no change): ");
        String type = scanner.nextLine().trim();
        if (!type.isEmpty()) targetUser.setUserType(type);

        System.out.println("✓ User updated successfully.\n");

        System.out.println("6. Demo the Bike Rental System");

    }
}
