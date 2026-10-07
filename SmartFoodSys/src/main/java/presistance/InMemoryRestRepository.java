package presistance;

import java.util.ArrayList;
import java.util.List;

import domain.Restaurant;
import domain.User;

public class InMemoryRestRepository implements ResturantRepository {
    private final List<Restaurant> restaurants = new ArrayList<>();

    
    
    
	public void save(Restaurant restaurant) {
        restaurants.add(restaurant);

		
		
	}

	public List<Restaurant> findAll() {
		
        return new ArrayList<>(restaurants);
	}


	public List<Restaurant> findOpenRestaurants() {
        List<Restaurant> openRestaurants = new ArrayList<>();

		
		 for (Restaurant restaurant : restaurants) {

			 
	            if (restaurant.isOpen()) {
	                openRestaurants.add(restaurant);
	            }
	        }
	        return openRestaurants;
		
	}
    
 
}
