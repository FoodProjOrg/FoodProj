package service;

import domain.User;
import presistance.UserRepository;

public class AuthService {
	private final UserRepository userRepository;
	

	
	
	 public AuthService(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
	 
	 public User login(String username,String password) {
		 User user = userRepository.findByUsername(username);
		 
		 if (user == null || !user.getPassword().equals(password)) {
			 throw new AuthenticationException("Invalid username or password");
		 }
		 
		 return user ; 
	 }
}
