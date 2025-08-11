package TaskTrackr.com.TaskTrackr.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import TaskTrackr.com.TaskTrackr.ServiceIMP.TaskServiceIMP;
import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.repositories.TaskRepository;

@RestController
@CrossOrigin()
@RequestMapping("/api/tasks")
public class TaskController {
	
	@Autowired
    private TaskServiceIMP taskService;
	
	@Autowired
    private TaskRepository taskRep;

    // Save a task for a specific user by user name
    @PostMapping("/save/username/{username}")
    public Task saveTask(@RequestBody Task task, @PathVariable String username) {
        return taskService.saveTask(task, username);
    }

    // Get all tasks for today by user name
    @GetMapping("/today/username/{username}")
    public List<Task> getTodayTasksByUsername(@PathVariable String username) {
        return taskService.getTasksByDate(username, LocalDate.now());
    }

    // Get completion percentage for tasks today by user name
    @GetMapping("/today/username/{username}/percentage")
    public double getTodayTaskCompletionPercentage(@PathVariable String username) {
        return taskService.getTaskCompletionPercentage(username, LocalDate.now());
    }
    
    
    @GetMapping("/{id}")
    public Task getTask(@PathVariable("id") Long id) {
		return taskService.getTask(id);
	}
    
    
    
    @PutMapping("/update-status/{id}/{status}")
    public Task updateTaskStatus(@PathVariable Long id, @PathVariable boolean status) {
        Task task = taskRep.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Task not found"));
        task.setStatus(status);
        return taskRep.save(task);
    }
    
    
    
    //overall percentage
    @GetMapping("/overall-completion/{userId}")
    public double getOverallTaskCompletion(@PathVariable Long userId) {
    
        List<Task> tasks = taskRep.findByUserId(userId); 
        if (tasks.isEmpty()) {
            return 0.0; // If no tasks exist for the user, return 0%
        }        
        long completedTasks = tasks.stream().filter(task -> task.isStatus() == true).count();
        return (completedTasks / (double) tasks.size()) * 100;
    }
    
    
    
    //get tasks on specific data
    @GetMapping("/by-date/{username}")
    public List<Task> getTasksByDate(
            @PathVariable String username,
            @RequestParam("date") String dateStr) {
    	System.out.println(username);
        LocalDate date = LocalDate.parse(dateStr);
        //LocalDate nextDay = date.plusDays(1); 
        return taskService.getTasksByDate(username, date);
    }
    
    
}
