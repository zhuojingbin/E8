public class ERyder {

    public static final double BASE_FARE = 2.0;
    public static final double PER_MINUTE_FARE = 0.5;

    private String bikeID;
    private int batteryLevel;
    private boolean isAvailable;
    private double totalRideTime;
    private String riderName;
    private String riderPhone;


    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double totalRideTime) {
        this.bikeID = bikeID;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.totalRideTime = totalRideTime;
    }


    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double totalRideTime, 
                  String riderName, String riderPhone) {
        this(bikeID, batteryLevel, isAvailable, totalRideTime); 
        this.riderName = riderName;
        this.riderPhone = riderPhone;
    }


    public double calculateFare() {
        return BASE_FARE + (totalRideTime * PER_MINUTE_FARE);
    }

   
    public void printRideDetails(double rideTime) {
        System.out.println("=== ERyder Ride Details ===");
        System.out.println("Bike ID: " + bikeID);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Availability: " + (isAvailable ? "Available" : "In Use"));
        System.out.println("Ride Time: " + rideTime + " minutes");
        System.out.println("Total Fare: $" + calculateFare());
        
    
        if (riderName != null && riderPhone != null) {
            System.out.println("Rider Name: " + riderName);
            System.out.println("Rider Phone: " + riderPhone);
        }
        System.out.println("---------------------------");
    }

    public String getBikeID() { return bikeID; }
    public int getBatteryLevel() { return batteryLevel; }
    public boolean isAvailable() { return isAvailable; }
    public double getTotalRideTime() { return totalRideTime; }
    public String getRiderName() { return riderName; }
    public String getRiderPhone() { return riderPhone; }
}
