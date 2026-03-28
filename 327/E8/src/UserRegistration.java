import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class UserRegistration {
    public static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY = 25.0;
    public static final double VIP_DISCOUNT_UNDER_18 = 20.0;
    public static final double VIP_BASE_FEE = 100.0;

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private double feeToCharge;
    private int cvv;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;

    private final Scanner scanner = new Scanner(System.in);

    public void registration() {
        System.out.println("Welcome to the ERyder Registration.");
        System.out.println("Here are your two options:");
        System.out.println("1. Register as a Regular User");
        System.out.println("2. Register as a VIP User");
        System.out.print("Please enter your choice (1 or 2): ");

        String choice = scanner.nextLine().trim();
        if (choice.equals("1")) {
            userType = "Regular User";
        } else if (choice.equals("2")) {
            userType = "VIP User";
        } else {
            System.out.println("Invalid choice. Going back to the start of the registration.");
            registration(); 
            return;
        }

        System.out.print("Enter your full name: ");
        fullName = scanner.nextLine().trim();

        System.out.print("Enter your email address: ");
        emailAddress = scanner.nextLine().trim();
        emailValid = analyseEmail(emailAddress);

        System.out.print("Enter your date of birth (YYYY-MM-DD): ");
        dateOfBirth = scanner.nextLine().trim();
        LocalDate dob;
        try {
            dob = LocalDate.parse(dateOfBirth, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (Exception e) {
            System.out.println("Invalid date format. Going back to the start of the registration.");
            registration();
            return;
        }
        ageValid = analyseAge(dob);

        System.out.print("Enter your card number (only Visa, MasterCard, American Express accepted): ");
        String cardNumStr = scanner.nextLine().trim();
        if (!cardNumStr.matches("\\d+")) {
            System.out.println("Card number must contain only digits. Going back to the start of the registration.");
            registration();
            return;
        }
        cardNumber = Long.parseLong(cardNumStr);
        cardNumberValid = analyseCardNumber(cardNumber);

        System.out.print("Enter your card expiry date (MM/YY): ");
        cardExpiryDate = scanner.nextLine().trim();
        cardStillValid = analyseCardExpiryDate(cardExpiryDate);

        System.out.print("Enter your CVV: ");
        String cvvStr = scanner.nextLine().trim();
        if (!cvvStr.matches("\\d+")) {
            System.out.println("CVV must contain only digits. Going back to the start of the registration.");
            registration();
            return;
        }
        cvv = Integer.parseInt(cvvStr);
        validCVV = analyseCVV(cvv);

        finalCheckpoint();
    }

    private boolean analyseEmail(String email) {
        if (email.contains("@") && email.contains(".")) {
            System.out.println("Email is valid");
            return true;
        } else {
            System.out.println("Invalid email address. Going back to the start of the registration");
            registration();
            return false;
        }
    }

    private boolean analyseAge(LocalDate dob) {
        LocalDate today = LocalDate.now();
        Period period = Period.between(dob, today);
        int years = period.getYears();

        boolean isBirthday = (dob.getMonthValue() == today.getMonthValue()) &&
                             (dob.getDayOfMonth() == today.getDayOfMonth());

        if (years < 12 || years > 120) {
            System.out.println("Looks like you are either too young or already dead. Sorry, you can't be our user. Have a nice day");
            System.exit(0);
        }

        if (userType.equals("VIP User")) {
            if (isBirthday && years <= 18 && years > 12) {
                System.out.println("Happy Birthday!");
                System.out.println("You get 25% discount on the VIP subscription fee for being born today and being under 18!");
                minorAndBirthday = true;
            } else if (!isBirthday && years <= 18 && years > 12) {
                System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
                minor = true;
            }
        }

    
        return true;
    }

    private boolean analyseCardNumber(long cardNum) {
        String cardNumStr = String.valueOf(cardNum);
        int firstTwoDigits = 0;
        int firstFourDigits = 0;

        if (cardNumStr.length() >= 2) {
            firstTwoDigits = Integer.parseInt(cardNumStr.substring(0, 2));
        }
        if (cardNumStr.length() >= 4) {
            firstFourDigits = Integer.parseInt(cardNumStr.substring(0, 4));
        }

        if ((cardNumStr.length() == 13 || cardNumStr.length() == 15) && cardNumStr.startsWith("4")) {
            cardProvider = "VISA";
        } else if (cardNumStr.length() == 16 && 
                   ((firstTwoDigits >= 51 && firstTwoDigits <= 55) || 
                    (firstFourDigits >= 2221 && firstFourDigits <= 2720))) {
            cardProvider = "MasterCard";
        } else if (cardNumStr.length() == 15 && (cardNumStr.startsWith("34") || cardNumStr.startsWith("37"))) {
            cardProvider = "American Express";
        } else {
            System.out.println("Sorry, but we accept only VISA, MasterCard, or American Express cards. Please try again with a valid card.");
            System.out.println("Going back to the start of the registration.");
            registration();
            return false;
        }
        return true;
    }

    private boolean analyseCardExpiryDate(String expiry) {
        try {
            String[] parts = expiry.split("/");
            if (parts.length != 2) throw new Exception();
            int month = Integer.parseInt(parts[0].trim());
            int year = Integer.parseInt(parts[1].trim()) + 2000;

            LocalDate today = LocalDate.now();
            int currentYear = today.getYear();
            int currentMonth = today.getMonthValue();

            if (year > currentYear || (year == currentYear && month >= currentMonth)) {
                System.out.println("The card is still valid");
                return true;
            } else {
                System.out.println("Sorry, your card has expired. Please use a different card.");
                System.out.println("Going back to the start of the registration process…");
                registration();
                return false;
            }
        } catch (Exception e) {
            System.out.println("Invalid expiry date format (expected MM/YY). Going back to the start of the registration process…");
            registration();
            return false;
        }
    }

    private boolean analyseCVV(int cvvInput) {
        String cvvStr = String.valueOf(cvvInput);
        if ((cardProvider.equals("American Express") && cvvStr.length() == 4) ||
            (cardProvider.equals("VISA") && cvvStr.length() == 3) ||
            (cardProvider.equals("MasterCard") && cvvStr.length() == 3)) {
            System.out.println("Card CVV is valid.");
            return true;
        } else {
            System.out.println("Invalid CVV for the given card.");
            System.out.println("Going back to the start of the registration process.");
            registration();
            return false;
        }
    }

    private void finalCheckpoint() {
        if (emailValid && ageValid && cardNumberValid && cardStillValid && validCVV) {
            chargeFees();
        } else {
            System.out.println("Sorry, your registration was unsuccessful due to the following reason(s)");
            if (!emailValid) System.out.println("Invalid email address");
            if (!ageValid) System.out.println("Invalid age");
            if (!cardNumberValid) System.out.println("Invalid card number");
            if (!cardStillValid) System.out.println("Card has expired");
            if (!validCVV) System.out.println("Invalid CVV");
            System.out.println("Going back to the start of the registration process.");
            registration();
        }
    }

    private void chargeFees() {
        if (minorAndBirthday) {
            feeToCharge = VIP_BASE_FEE * (1 - VIP_DISCOUNT_UNDER_18_BIRTHDAY / 100.0);
        } else if (minor) {
            feeToCharge = VIP_BASE_FEE * (1 - VIP_DISCOUNT_UNDER_18 / 100.0);
        } else {
            feeToCharge = VIP_BASE_FEE;
        }

        String cardNumberStr = String.valueOf(cardNumber);
        String lastFour = cardNumberStr.substring(Math.max(0, cardNumberStr.length() - 4));
        System.out.printf("Thank you for your payment. A fee of %.2f has been charged to your card ending with %s%n", feeToCharge, lastFour);
    }

    @Override
    public String toString() {
        String cardNumberStr = String.valueOf(cardNumber);
        String censoredPart;
        if (cardNumberStr.length() > 4) {
            censoredPart = cardNumberStr.substring(0, cardNumberStr.length() - 4).replaceAll(".", "*");
        } else {
            censoredPart = "";
        }
        String lastFourDigits = cardNumberStr.substring(Math.max(0, cardNumberStr.length() - 4));

        String censoredNumber = censoredPart + lastFourDigits;

        return "Registration successful! Here are your details:\n" +
               "User Type: " + userType + "\n" +
               "Full Name: " + fullName + "\n" +
               "Email Address: " + emailAddress + "\n" +
               "Date of Birth: " + dateOfBirth + "\n" +
               "Card Number: " + censoredNumber + "\n" +
               "Card Provider: " + cardProvider + "\n" +
               "Card Expiry Date: " + cardExpiryDate;
    }
}
