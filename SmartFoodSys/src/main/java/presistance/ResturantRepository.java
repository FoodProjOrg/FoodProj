package presistance;

import java.util.List;
import java.util.Optional;

import domain.Restaurant;

public interface ResturantRepository {
    void save(Restaurant restaurant);

    List<Restaurant> findAll();
    

    
    List<Restaurant> findOpenRestaurants();

	Optional<Restaurant> findById(int restaurantId);



}
