package TaskTrackr.com.TaskTrackr.controllers.ManagerControllerServices;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.LoginServiceIMP;
import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.SearchServicesIMP;
import TaskTrackr.com.TaskTrackr.entites.Manager;
import TaskTrackr.com.TaskTrackr.entites.User;

import java.util.*;

@RestController
@CrossOrigin
@RequestMapping("api/manager/")
public class ManagerMainServiceController {
	
	
	@Autowired
	private SearchServicesIMP searchServices;
	
	@Autowired
	private LoginServiceIMP loginService;
	
	// fetch all users by manager id
	@GetMapping("team/{managerId}")
	public ResponseEntity<List<User>> getTeam(@PathVariable("managerId") Long managerId) throws BadRequestException{
		try {
			return ResponseEntity.status(HttpStatus.OK).body(searchServices.getTeam(managerId));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : "+ e.getMessage());
		}
	}
	
	
	@GetMapping("managerById/{id}")
	public ResponseEntity<Manager> getManagerById(@PathVariable("id") Long managerId) throws BadRequestException{
		System.out.println("Id : " + managerId);
		try {
			
			return ResponseEntity.status(HttpStatus.OK).body(loginService.getManagerById(managerId));
			
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
		
	}
	
	
}
