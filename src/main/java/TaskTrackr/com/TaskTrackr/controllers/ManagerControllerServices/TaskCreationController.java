package TaskTrackr.com.TaskTrackr.controllers.ManagerControllerServices;



import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TaskTrackr.com.TaskTrackr.DTOs.TaskCreateRequest;
import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.TaskCreationServiceIMP;
import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.entites.User;


@RestController
@RequestMapping("api/manager/")
@CrossOrigin
public class TaskCreationController {
	
	
	@Autowired
	private TaskCreationServiceIMP taskCreationServices;
	
	
	
	
	//CREATE NEW TASK & ASSIGN TO EXISTING USER.
	@PostMapping("create/task")
	public ResponseEntity<Task> createTask(@RequestBody TaskCreateRequest TaskDetails) throws BadRequestException{
		try {
			return ResponseEntity.status(HttpStatus.OK).body(taskCreationServices.createTask(TaskDetails));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
	}
	
	
	
	//GET USER BY TASK ID
	@GetMapping("userByTaskId/{taskId}")
	public ResponseEntity<User> getUserByTaskId(@PathVariable("taskId") Long taskId) throws BadRequestException{
		
		try {
			return ResponseEntity.status(HttpStatus.OK).body(taskCreationServices.getUserByTaskId(taskId));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
		
	}
	
	
	
	//GET TASKS LIST BY USER ID;
	@GetMapping("userTasksList/{userId}")
	public ResponseEntity<List<Task>> getUserTasks(@PathVariable("userId") Long userId) throws BadRequestException{
		
		try {
			return ResponseEntity.status(HttpStatus.OK).body(taskCreationServices.getUserTasksByUserId(userId));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}	
	}
	
}
