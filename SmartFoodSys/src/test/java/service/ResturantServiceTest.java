package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import domain.Restaurant;
import presistance.InMemoryRestRepository;
import presistance.ResturantRepository;

public class ResturantServiceTest {

    @Test
    public void onlyOpenRestaurantsAreReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant openRestaurant =
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        Restaurant closedRestaurant =
                new Restaurant(2, "Pizza House", false, 10.0, 20.0);

        repository.save(openRestaurant);
        repository.save(closedRestaurant);

        ResturantService service = new ResturantService(repository);

        List<Restaurant> result = service.getAvailableRestaurants();

        assertEquals(1, result.size());
        assertTrue(result.contains(openRestaurant));
    }
    
    @Test
    public void noClosedRestaurantsAreReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant first =
                new Restaurant(1, "Burger House", false, 10.0, 20.0);

        Restaurant second =
                new Restaurant(2, "Pizza House", false, 10.0, 20.0);

        repository.save(first);
        repository.save(second);

        ResturantService service = new ResturantService(repository);

        List<Restaurant> result = service.getAvailableRestaurants();

        assertTrue(result.isEmpty());
    }
    
    @Test
    public void emptyRepositoryReturnsNoRestaurants() {

        ResturantRepository repository = new InMemoryRestRepository();

        ResturantService service = new ResturantService(repository);

        List<Restaurant> result = service.getAvailableRestaurants();

        assertTrue(result.isEmpty());
    }
    
    @Test
    public void allOpenRestaurantsAreReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant first =
                new Restaurant(1, "Burger House", true, 10.0, 20.0);

        Restaurant second =
                new Restaurant(2, "Pizza House", true, 10.0, 20.0);

        repository.save(first);
        repository.save(second);

        ResturantService service = new ResturantService(repository);

        List<Restaurant> result = service.getAvailableRestaurants();

        assertEquals(2, result.size());
        assertTrue(result.contains(first));
        assertTrue(result.contains(second));
    }
    
    
}