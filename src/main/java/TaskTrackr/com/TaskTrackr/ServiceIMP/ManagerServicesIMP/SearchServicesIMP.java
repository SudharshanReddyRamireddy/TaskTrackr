package TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP;

import java.util.List;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.entites.Manager;
import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.repositories.ManagerRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;

@Service
public class SearchServicesIMP {
	
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private ManagerRepository managerRepo;
	
	
	
	
	// fetching team by manager id
	public List<User> getTeam(Long managerId) throws BadRequestException{
		Optional<Manager> manager = managerRepo.findById(managerId);
		if(manager.isPresent()) {
			return userRepo.findByManagerId(managerId);
		}else {
			throw new BadRequestException("MANAGER NOT FOUND WITH ID : " + managerId);
		}
	}
	
	

}
