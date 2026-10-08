package presistance;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import domain.Restaurant;
import domain.User;

public class InMemoryRestRepository implements ResturantRepository {
    private final List<Restaurant> restaurants = new ArrayList<>();

    
    
    
	public void save(Restaurant restaurant) {
        restaurants.add(restaurant);
		
	}
	
	
	 public Optional<Restaurant> findById(int id) {
		 

		    for (Restaurant restaurant : restaurants) {
		        if (restaurant.getId() == id) {
		            return Optional.of(restaurant);
		        }
		    }

		    return Optional.empty();
		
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
