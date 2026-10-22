package Strategy;


import java.util.List;
import java.util.Optional;

import domain.Driver;

public interface DriverSelectionStrategy {
	
    Optional<Driver> selectDriver(List<Driver> drivers);

	

}
