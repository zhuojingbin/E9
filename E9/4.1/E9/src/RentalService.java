import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private List<String> activeRentals;
    private UserService userService;
    private BikeService bikeService;

    public RentalService(UserService userService, BikeService bikeService) {
        this.activeRentals = new ArrayList<>();
        this.userService = userService;
        this.bikeService = bikeService;
    }

    /**
     * @param userId 
     * @param bikeId 
     * @return 
     */
    public boolean startRental(String userId, String bikeId) {
        // 1. 验证用户有效性
        if (!userService.validateUser(userId)) {
            return false;
        }
        // 2. 预约自行车
        if (bikeService.reserveBike(bikeId)) {
            activeRentals.add(userId + "-" + bikeId); 
            return true;
        }
        return false;
    }

    /**
     * @param userId 
     * @param bikeId 
     */
    public void endRental(String userId, String bikeId) {
        String rentalKey = userId + "-" + bikeId;
        if (activeRentals.contains(rentalKey)) {
            bikeService.releaseBike(bikeId);
            activeRentals.remove(rentalKey);
        }
    }

    /**
     * @return 
     */
    public List<String> getActiveRentals() {
        return new ArrayList<>(activeRentals); 
    }
}
