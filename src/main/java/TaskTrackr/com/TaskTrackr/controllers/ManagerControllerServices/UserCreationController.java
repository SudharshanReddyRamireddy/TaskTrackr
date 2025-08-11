package TaskTrackr.com.TaskTrackr.controllers.ManagerControllerServices;



import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.UserSaveServiceIMP;
import TaskTrackr.com.TaskTrackr.entites.User;


@RestController
@RequestMapping("api/manager/")
@CrossOrigin
public class UserCreationController {
	
	//SAVE NEW USER WITH MANAGER ID
	
	@Autowired
	private UserSaveServiceIMP userSaveServiceIMP;
	
	
	
	
	//save new user
	@PostMapping("saveUser/{managerId}")
	public ResponseEntity<Object> saveUser(@RequestBody User user ,@PathVariable("managerId") Long managerId) throws BadRequestException{
		
		try {
			return ResponseEntity.status(HttpStatus.OK).body(userSaveServiceIMP.saveUser(user, managerId));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
	
	
	
}
