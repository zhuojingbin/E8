public class Main {
    public static void main(String[] args) {
        System.out.println("=== ERyder E-Bike Test ===");
        ERyder bike1 = new ERyder("E001", 70, true, 10.0);
        bike1.printRideDetails(10);

        ERyder bike2 = new ERyder("E002", 85, false, 20.0, "Alice", "138-1234-5678");
        bike2.printRideDetails(20);

        System.out.println("\n=== Feedback Analysis Test ===");
        String feedback1 = "The e-bike was very comfortable and easy to use. ";
        String feedback2 = "The battery lasted longer than expected. ";
        String feedback3 = "I would definitely use ERyder again! ";
        String feedback4 = "The app interface was user-friendly. ";
        String feedback5 = "The customer support was helpful when I had a question.";

        Feedback user1 = new Feedback("John", "Doe", "john.doe@example.com");
        user1.analyseFeedback(true, feedback1, feedback2, feedback3, feedback4, feedback5);
        System.out.println("User 1 Feedback:\n" + user1);

        Feedback user2 = new Feedback("Jane", "Smith", "jane.smith@example.com");
        user2.analyseFeedback(false, feedback1, feedback2, feedback3, feedback4, feedback5);
        System.out.println("\nUser 2 Feedback:\n" + user2);

        // === NEW: Launch AdminPanel ===
        System.out.println("\n=== ERyder Administrator Panel ===");
        AdminPanel admin = new AdminPanel();
        admin.userManagementOptions(); 
    }
}
