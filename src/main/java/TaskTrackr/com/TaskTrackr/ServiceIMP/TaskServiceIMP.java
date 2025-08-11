package TaskTrackr.com.TaskTrackr.ServiceIMP;


import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.repositories.TaskRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;

@Service
public class TaskServiceIMP {
	
	@Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // Save task to specific user (username as identifier)
    public Task saveTask(Task task, String username) {
 
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User with username " + username + " not found"));

        task.setUser(user); // Set user to the task
        return taskRepository.save(task); // Save task
    }

    // Get tasks by username and date
    public List<Task> getTasksByDate(String username, LocalDate date) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User with username " + username + " not found"));

        return taskRepository.findByUserIdAndDueDate(user.getId(), date);
    }

    // Calculate completion percentage for tasks on a specific date
    public double getTaskCompletionPercentage(String username, LocalDate date) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User with username " + username + " not found"));

        List<Task> tasks = taskRepository.findByUserIdAndDateOfCreate(user.getId(), date);
        if (tasks.isEmpty()) return 0.0;

        long completed = tasks.stream().filter(Task::isStatus).count();
        return (double) completed / tasks.size() * 100;
    }
    
    
    
    
    
    
    // get Task By Task Id
    public Task getTask(Long id) {
    	Task task = taskRepository.findById(id).orElseThrow(() -> new NoSuchElementException("TASK NOT FOUND ON ID : " + id));
    	
    	return task;
    }
    
    
    
    
	
	
}
