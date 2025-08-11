package TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.DTOs.TaskCreateRequest;
import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.repositories.TaskRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;

@Service
public class TaskCreationServiceIMP {
	
	@Autowired
	private TaskRepository taskRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	
	//create a new task and assign to user;
	public Task createTask(TaskCreateRequest taskDetails) {
		Optional<User> existingUser = userRepo.findById(taskDetails.getUserId());
		if(existingUser.isEmpty()) {
			throw new NoSuchElementException("USER NOT FOUND WITH ID : " + taskDetails.getUserId());
		}else {
			Task task = new Task();
			task.setTitle(taskDetails.getTitle());
			task.setDescription(taskDetails.getDescription());
			task.setStatus(taskDetails.isStatus());
			task.setDateOfCreate(taskDetails.getDateOfCreate());
			task.setDateOfCompletion(taskDetails.getDateOfCompletion());
			task.setDueDate(taskDetails.getDueDate());
			task.setPriority(taskDetails.getPriority());
			task.setUser(existingUser.get());
			return taskRepo.save(task);
		}
		
		
	}
	
	
	
	// fecth user by task id 
	public User getUserByTaskId(Long taskId) {
		
		Optional<Task> existingTask = taskRepo.findById(taskId);
		if(existingTask.isEmpty()) {
			throw new NoSuchElementException("TASK NOT FOUND ON THIS ID : " + taskId);
		}else {
			return existingTask.get().getUser();
		}
	}

	
	
	public List<Task> getUserTasksByUserId(Long userId) throws BadRequestException{
		
		Optional<User> existingUser = userRepo.findById(userId);
		if(existingUser.isEmpty()) {
			throw new BadRequestException("USER NOT FOUND IN ID : " + userId);
		}else {
			return taskRepo.findByUserId(userId);
		}
	}
}
