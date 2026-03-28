public class Feedback {
    private String firstName;
    private String lastName;
    private String email;
    private String completeFeedback;
    private String reviewID;
    private boolean longFeedback;

    public Feedback(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public void analyseFeedback(boolean useConcatenation, 
                                String sent1, String sent2, String sent3, String sent4, String sent5) {
        
        if (useConcatenation) {
       
            completeFeedback = feedbackUsingConcatenation(sent1, sent2, sent3, sent4, sent5);
        } else {

            completeFeedback = feedbackUsingStringBuilder(sent1, sent2, sent3, sent4, sent5);
        }

        longFeedback = checkFeedbackLength(completeFeedback);

        createReviewID(firstName, lastName, completeFeedback);
    }

    private String feedbackUsingConcatenation(String s1, String s2, String s3, String s4, String s5) {
        return s1 + s2 + s3 + s4 + s5;
    }

    private String feedbackUsingStringBuilder(String s1, String s2, String s3, String s4, String s5) {
        StringBuilder sb = new StringBuilder();
        sb.append(s1).append(s2).append(s3).append(s4).append(s5);
        return sb.toString();
    }

    private boolean checkFeedbackLength(String feedback) {
        return feedback.length() > 500;
    }

    private void createReviewID(String fName, String lName, String feedback) {
        String namePart = (fName + lName).substring(2, 6).toUpperCase();

        String feedbackPart = "";
        if (feedback.length() >= 15) {
            feedbackPart = feedback.substring(10, 15).toLowerCase();
        } else {
            int end = Math.min(15, feedback.length());
            int start = Math.max(0, end - 5); 
            feedbackPart = feedback.substring(start, end).toLowerCase();
        }

        int length = feedback.length();
        long timestamp = System.currentTimeMillis();


        reviewID = (namePart + feedbackPart + length + "_" + timestamp).replace(" ", "");
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", completeFeedback='" + completeFeedback + '\'' +
                ", longFeedback=" + (longFeedback ? "Yes" : "No") +
                ", reviewID='" + reviewID + '\'' +
                '}';
    }
}
