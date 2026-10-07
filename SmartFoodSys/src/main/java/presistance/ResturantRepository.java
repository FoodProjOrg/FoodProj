package presistance;

import java.util.List;

import domain.Restaurant;

public interface ResturantRepository {
    void save(Restaurant restaurant);

    List<Restaurant> findAll();
    
    
    
    List<Restaurant> findOpenRestaurants();


}
