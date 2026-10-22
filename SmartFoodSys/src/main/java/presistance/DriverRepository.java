package presistance;



import java.util.List;
import java.util.Optional;
import domain.Driver;

public interface DriverRepository {
   
	void save(Driver driver);

    Optional<Driver> findById(int id);

    List<Driver> findAll();

	//<Driver> findAll();
    
}
