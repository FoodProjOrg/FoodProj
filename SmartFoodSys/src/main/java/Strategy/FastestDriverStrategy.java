package Strategy;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import domain.Driver;

public class FastestDriverStrategy implements DriverSelectionStrategy{

	@Override
	public Optional<Driver> selectDriver(List<Driver> drivers) {
		
		 return drivers.stream()
	                .filter(Driver::isAvailable)
	                .min(Comparator.comparingDouble(
	                        Driver::getEstiDeliveryMin));
	    }
	}
