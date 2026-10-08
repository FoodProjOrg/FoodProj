package service;

import java.util.List;
import java.util.stream.Collectors;

import domain.Menu;
import domain.Restaurant;

import presistance.ResturantRepository;


public class ResturantService {
    private final ResturantRepository restaurantRepository;

    
    public ResturantService(ResturantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }
    
    public List<Restaurant> getAvailableRestaurants() {
        return restaurantRepository.findOpenRestaurants();
    }
    
    
    public List<Menu> getAvailableMenu(int restaurantId) {
        Restaurant r = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + restaurantId));
        return r.getMenu().stream()
                .filter(Menu::isAvailable)
                .collect(Collectors.toList());
    }

    
    
}
