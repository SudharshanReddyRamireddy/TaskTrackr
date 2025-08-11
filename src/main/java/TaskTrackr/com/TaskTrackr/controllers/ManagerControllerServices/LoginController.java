package TaskTrackr.com.TaskTrackr.controllers.ManagerControllerServices;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TaskTrackr.com.TaskTrackr.DTOs.ManagerLoginRequest;
import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.LoginServiceIMP;
import TaskTrackr.com.TaskTrackr.entites.Manager;

@RestController
@CrossOrigin
@RequestMapping("api/manager/")
public class LoginController {
	
	//1.MANAGER CREATION
	//2.MANAGER LOGIN/AUTHATICATION FUNCTIONALATY
	
	
	@Autowired
	private LoginServiceIMP loginService;
	
	
	
	
	@PostMapping("manager/create")
	public ResponseEntity<Manager> createManager(@RequestBody Manager manager) throws BadRequestException{
		try {
			return ResponseEntity.status(HttpStatus.OK).body(loginService.createManager(manager));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
		
	}
	
	
	
	@PostMapping("login")
	public ResponseEntity<Manager> loginManager(@RequestBody ManagerLoginRequest managerLoginRequest) throws BadRequestException{
		
		try {
			Manager manager = loginService.checkLoginRequest(managerLoginRequest);
			return ResponseEntity.status(HttpStatus.OK).body(manager);
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
	}
	
	
	
	
}
