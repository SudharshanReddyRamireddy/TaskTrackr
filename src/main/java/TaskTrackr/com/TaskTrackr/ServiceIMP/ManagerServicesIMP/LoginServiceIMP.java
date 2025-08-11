package TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.DTOs.ManagerLoginRequest;
import TaskTrackr.com.TaskTrackr.DTOs.PasswordUpdateRequest;
import TaskTrackr.com.TaskTrackr.entites.Manager;
import TaskTrackr.com.TaskTrackr.repositories.ManagerRepository;

@Service
public class LoginServiceIMP {
	
	
	@Autowired
	private ManagerRepository managerRepo;
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	//get manager by username
		public Manager getManagerByUsername(String username){
			return managerRepo.findByUsername(username).orElseThrow(() -> new NoSuchElementException("MANAGER NOT FOUND WITH USERNAME : " + username));
		}
	
	//get manager by username
//	public Manager getManagerByUsername(String username){
//		return managerRepo.findByEmailId(username).orElseThrow(() -> new NoSuchElementException("MANAGER NOT FOUND WITH USERNAME : " + username));
//	}
	
	
	
	//get manager by email id
	public Manager getManagerByEmail(String emailId){
		return managerRepo.findByEmailId(emailId).orElseThrow(() -> new NoSuchElementException("MANAGER NOT FOUND WITH EMAILID : " + emailId));
	}
	
	// get manager by id 
	public Manager getManagerById(Long managerId) {
		return managerRepo.findById(managerId).orElseThrow(() -> new NoSuchElementException("MANAGER NOT FOUND WITH ID : " + managerId));
	}
	
	
	// create manager
	public Manager createManager(Manager manager) throws BadRequestException {
		Optional<Manager> isExist = managerRepo.findByUsername(manager.getUsername());
		if(isExist.isPresent()) {
			throw new BadRequestException("USERNAME ALREADY EXIST");
		}else {
			String encryptPassword = passwordEncoder.encode(manager.getPassword());
			manager.setPassword(encryptPassword);
			return managerRepo.save(manager);	
		}
		
	}
	
	
	
	// check login request
	public Manager checkLoginRequest(ManagerLoginRequest managerLoginRequest) throws BadRequestException {
		Optional<Manager> manager = managerRepo.findByUsername(managerLoginRequest.getUsername());
		if(manager.isPresent()) {
			 boolean isValid = passwordEncoder.matches(managerLoginRequest.getPassword(), manager.get().getPassword());
			 if(isValid) {
				 return manager.get();
			 }else {
				 throw new BadRequestException("INCORRRECT PASSWORD");
			 }
		}else {
			throw new BadRequestException("USERNAME NOT EXIST....!");
		}
	}
	
	
	
	//Update-profile Details by username
	public String updateProfile(String userName , Manager updatedManager) {
		
		Manager existingManager = managerRepo.findByUsername(userName).orElseThrow(()-> new  NoSuchElementException("MANAGER NOT FOUND WITH USERNAME : " + userName ));
		
		existingManager.setName(updatedManager.getName());
	    existingManager.setCompany(updatedManager.getCompany());
	    existingManager.setRole(updatedManager.getRole());
	    existingManager.setAddress(updatedManager.getAddress());
	    existingManager.setEmailId(updatedManager.getEmailId());
	    existingManager.setMobileNo(updatedManager.getMobileNo());
	    existingManager.setGender(updatedManager.getGender());
	    existingManager.setDateOfBirth(updatedManager.getDateOfBirth());
	    existingManager.setState(updatedManager.getState());
	    existingManager.setCountry(updatedManager.getCountry());

	    // Save updated manager
	    managerRepo.save(existingManager);

	    return "Profile updated successfully.";
		
	}
	
	
	
	//update password
	public String passwordUpdate(PasswordUpdateRequest passwordUpdateDetails) throws BadRequestException {
		
		Manager existingManager = managerRepo.findByUsername(passwordUpdateDetails.getUserName()).orElseThrow(()-> new BadRequestException("MANAGER NOT FOUND WITH USERNAME " + passwordUpdateDetails.getUserName()));
		
		boolean isValid = passwordEncoder.matches(passwordUpdateDetails.getCurrentPassword(), existingManager.getPassword());
		if(isValid) {
			String newEncryptPassword  = passwordEncoder.encode(passwordUpdateDetails.getNewPassword());
			existingManager.setPassword(newEncryptPassword);
			managerRepo.save(existingManager);
			return "PASSWORD UPDATED SUCCESSFULLY...";
		}else {
			throw new BadRequestException("PASSWORD INCORRECT");
		}
	}
}
