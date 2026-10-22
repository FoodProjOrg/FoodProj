package presistance;


import java.util.List;
import java.util.Optional;

import domain.Driver;
import java.util.ArrayList;

public class InMemDriverRepository implements DriverRepository {

    private final List<Driver> drivers = new ArrayList<>();

    public void save(Driver driver) {
    	drivers.add(driver);
    }
	
    public Optional<Driver> findById(int id) {
        for (Driver driver : drivers) {
            if (driver.getId() == id) {
                return Optional.of(driver);
            }
         
        } 
        return Optional.empty();
        
}


	public List<Driver> findAll() {
	
  return new ArrayList<>(drivers);
	}

//	public List<Driver> findAll(){
//        return new ArrayList<>(drivers);
//
//	}
}

