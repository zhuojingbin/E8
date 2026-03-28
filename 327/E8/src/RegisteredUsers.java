

public class RegisteredUsers {
    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardExpiryDate;
    private String cardProvider;
    private int cvv;
    private String userType;
    private String[] lastThreeTrips; // exactly 3 elements

    // Constructor — accepts all fields including lastThreeTrips array
    public RegisteredUsers(String fullName, String emailAddress, String dateOfBirth,
                          long cardNumber, String cardExpiryDate, String cardProvider,
                          int cvv, String userType, String[] lastThreeTrips) {
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.dateOfBirth = dateOfBirth;
        this.cardNumber = cardNumber;
        this.cardExpiryDate = cardExpiryDate;
        this.cardProvider = cardProvider;
        this.cvv = cvv;
        this.userType = userType;
        this.lastThreeTrips = lastThreeTrips != null ? lastThreeTrips : new String[3];
    }

    // Getters
    public String getFullName() { return fullName; }
    public String getEmailAddress() { return emailAddress; }
    public String getDateOfBirth() { return dateOfBirth; }
    public long getCardNumber() { return cardNumber; }
    public String getCardExpiryDate() { return cardExpiryDate; }
    public String getCardProvider() { return cardProvider; }
    public int getCvv() { return cvv; }
    public String getUserType() { return userType; }
    public String[] getLastThreeTrips() { return lastThreeTrips.clone(); } // defensive copy

    // Setters
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public void setCardNumber(long cardNumber) { this.cardNumber = cardNumber; }
    public void setCardExpiryDate(String cardExpiryDate) { this.cardExpiryDate = cardExpiryDate; }
    public void setCardProvider(String cardProvider) { this.cardProvider = cardProvider; }
    public void setCvv(int cvv) { this.cvv = cvv; }
    public void setUserType(String userType) { this.userType = userType; }
    public void setLastThreeTrips(String[] lastThreeTrips) {
        if (lastThreeTrips != null) {
            this.lastThreeTrips = lastThreeTrips.clone();
        }
    }

         @Override
        public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Registered User Details:\n");
        sb.append("Full Name: ").append(fullName).append("\n");
        sb.append("Email Address: ").append(emailAddress).append("\n");
        sb.append("Date of Birth: ").append(dateOfBirth).append("\n");
        sb.append("Card Number: ").append(cardNumber).append("\n");
        sb.append("Card Expiry Date: ").append(cardExpiryDate).append("\n");
        sb.append("Card Provider: ").append(cardProvider).append("\n");
        sb.append("CVV: ").append(cvv).append("\n");
        sb.append("User Type: ").append(userType).append("\n");
        sb.append("Last Three Trips:\n");
        if (lastThreeTrips != null) {
            for (int i = 0; i < lastThreeTrips.length; i++) {
                String trip = lastThreeTrips[i] != null ? lastThreeTrips[i] : "(no trip recorded)";
                sb.append("  [").append(i + 1).append("] ").append(trip).append("\n");
            }
        } else {
            sb.append("  (none)\n");
        }
        return sb.toString();
    }
}
