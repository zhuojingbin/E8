import java.time.LocalDateTime;
import java.util.ArrayList;

public class BikeDatabase {
    public static final ArrayList<Bike> bikes = new ArrayList<>();

    static {
        bikes.add(new Bike("E001", true, 85, LocalDateTime.now().minusHours(2), "NJIT Gate 5"));
        bikes.add(new Bike("E002", false, 42, LocalDateTime.now().minusMinutes(15), "Wending Square"));
        bikes.add(new Bike("E003", true, 96, LocalDateTime.now().minusDays(1), "Library Entrance"));
        bikes.add(new Bike("E004", true, 63, LocalDateTime.now().minusHours(5), "Student Union"));
        bikes.add(new Bike("E005", false, 18, LocalDateTime.now().minusMinutes(45), "Gym Parking Lot"));
    }
}
