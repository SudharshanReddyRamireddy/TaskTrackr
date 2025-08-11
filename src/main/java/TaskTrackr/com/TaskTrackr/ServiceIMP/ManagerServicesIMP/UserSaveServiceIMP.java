package TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.entites.Manager;
import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.repositories.ManagerRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class UserSaveServiceIMP {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private ManagerRepository managerRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	// save user along with manager
	@Transactional
	public User saveUser(User user, Long managerId) throws BadRequestException {
		Optional<Manager> manager = managerRepo.findById(managerId);
		if(manager.isPresent()) {
			String encryptPassword = passwordEncoder.encode(user.getPassword());
			Optional<User> ExistingUser = userRepo.findByUsername(user.getUsername());
			if(ExistingUser.isPresent()) {
				throw new BadRequestException("USERNAME ALREADY EXIST");
			}
			user.setPassword(encryptPassword);
			user.setManager(manager.get());
			return userRepo.save(user);
		}else {
			throw new NoSuchElementException("MANAGER NOT FOUND WITH ID : " + managerId);
		}
	}
	
	
	
	

}
