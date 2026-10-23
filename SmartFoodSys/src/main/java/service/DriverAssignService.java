package service;

import java.util.List;
import java.util.Optional;

import Strategy.DriverSelectionStrategy;
import domain.Driver;
import domain.Order;
import presistance.DriverRepository;

public class DriverAssignService {
	
	private  DriverRepository driverRepository;
    private DriverSelectionStrategy selectionStrategy = null;
	
    

    public DriverAssignService( DriverRepository driverRepository,DriverSelectionStrategy selectionStrategy) {

        this.driverRepository = driverRepository;
        this.selectionStrategy = selectionStrategy;
    }
    
    //List<Driver> drivers = driverRepository.findAll();
   
    
    public Driver assignDriver(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (order.getAssignedDriver() != null) {
            throw new IllegalStateException(
                    "Order already has an assigned driver");
        }

       List<Driver> drivers = driverRepository.findAll();

        Optional<Driver> selectedDriver =
                selectionStrategy.selectDriver(drivers);

        Driver driver = selectedDriver.orElseThrow(
                () -> new IllegalStateException(
                        "No available driver found"));

        order.assignDriver(driver);
        driver.markBusy();

        return driver;
    }
}
