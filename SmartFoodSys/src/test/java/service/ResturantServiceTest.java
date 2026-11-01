package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import domain.Menu;
import domain.Restaurant;
import presistance.InMemoryRestRepository;
import presistance.ResturantRepository;

public class ResturantServiceTest {

    @Test
    public void onlyOpenRestaurantsAreReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant openRestaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        Restaurant closedRestaurant =
                new Restaurant(
                        2,
                        "Pizza House",
                        "pizzahouse@example.com",
                        false,
                        10.0,
                        20.0
                );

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
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        false,
                        10.0,
                        20.0
                );

        Restaurant second =
                new Restaurant(
                        2,
                        "Pizza House",
                        "pizzahouse@example.com",
                        false,
                        10.0,
                        20.0
                );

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
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        Restaurant second =
                new Restaurant(
                        2,
                        "Pizza House",
                        "pizzahouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        repository.save(first);
        repository.save(second);

        ResturantService service = new ResturantService(repository);

        List<Restaurant> result = service.getAvailableRestaurants();

        assertEquals(2, result.size());
        assertTrue(result.contains(first));
        assertTrue(result.contains(second));
    }

    @Test
    public void onlyAvailableMenuItemsAreReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        Menu burger = new Menu(1, "Burger", 20.0, true);
        Menu pizza = new Menu(2, "Pizza", 30.0, false);

        restaurant.addMenuItem(burger);
        restaurant.addMenuItem(pizza);

        repository.save(restaurant);

        ResturantService service = new ResturantService(repository);

        List<Menu> result = service.getAvailableMenu(1);

        assertEquals(1, result.size());
        assertTrue(result.contains(burger));
    }

    @Test
    public void menuItemPriceIsReturnedCorrectly() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        Menu burger = new Menu(1, "Burger", 20.0, true);

        restaurant.addMenuItem(burger);
        repository.save(restaurant);

        ResturantService service = new ResturantService(repository);

        List<Menu> result = service.getAvailableMenu(1);

        assertEquals(20.0, result.get(0).getPrice());
    }

    @Test
    public void unavailableMenuItemsAreNotReturned() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        Menu burger = new Menu(1, "Burger", 20.0, false);
        Menu pizza = new Menu(2, "Pizza", 30.0, false);

        restaurant.addMenuItem(burger);
        restaurant.addMenuItem(pizza);

        repository.save(restaurant);

        ResturantService service = new ResturantService(repository);

        List<Menu> result = service.getAvailableMenu(1);

        assertTrue(result.isEmpty());
    }

    @Test
    public void emptyMenuReturnsNoItems() {

        ResturantRepository repository = new InMemoryRestRepository();

        Restaurant restaurant =
                new Restaurant(
                        1,
                        "Burger House",
                        "burgerhouse@example.com",
                        true,
                        10.0,
                        20.0
                );

        repository.save(restaurant);

        ResturantService service = new ResturantService(repository);

        List<Menu> result = service.getAvailableMenu(1);

        assertTrue(result.isEmpty());
    }

    @Test
    public void nonExistingRestaurantMenuIsRejected() {

        ResturantRepository repository = new InMemoryRestRepository();

        ResturantService service = new ResturantService(repository);

        assertThrows(
            IllegalArgumentException.class,
            () -> service.getAvailableMenu(999)
        );
    }
}