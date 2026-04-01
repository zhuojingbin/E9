import java.util.List;
import java.util.stream.Collectors;

public class BikeService {
    private List<Bike> bikeDatabase; 

    public BikeService(List<Bike> bikeDatabase) {
        this.bikeDatabase = bikeDatabase;
    }

    /**
     * @param location 
     * @return 
     */
    public List<Bike> findAvailableBikes(String location) {
        return bikeDatabase.stream()
                .filter(bike -> bike.isAvailable() && bike.getLocation().equals(location))
                .collect(Collectors.toList());
    }
}
