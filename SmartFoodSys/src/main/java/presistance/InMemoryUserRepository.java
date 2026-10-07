package presistance;

import java.util.ArrayList;
import java.util.List;

import domain.User;

public class InMemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>();

	
	public void save(User user) {
        users.add(user);

	}

	public User findByUsername(String username) {
		for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
		}
		
		return null;
	}

}
