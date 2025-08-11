package TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.repositories.TaskRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;

@Service
public class PerformanceServiceIMP {
	
	@Autowired
    private UserRepository userRepository; // here, get users by manager id

    @Autowired
    private TaskRepository taskRepository; // here, get tasks by user

    public double getTeamOverallPerformance(Long managerId) {
        // Fetch all users under the manager
        List<User> teamUsers = userRepository.findByManagerId(managerId);
        if (teamUsers.isEmpty()) {
            return 0.0; // No team means no performance
        }

        // Collect all tasks for all users in the team
        List<Task> allTasks = new ArrayList<>();
        for (User user : teamUsers) {
            List<Task> userTasks = taskRepository.findByUser(user);
            allTasks.addAll(userTasks);
        }

        System.out.println("Is Tasks List Emptay : " + allTasks.isEmpty());
        if (allTasks.isEmpty()) {
            return 0.0; // No tasks means no performance
        }

        // Count completed tasks
        long completedCount = allTasks.stream()
                .filter(Task::isStatus) // status=true means completed
                .count();

        // Calculate performance %
        double performancePercent = ((double) completedCount / allTasks.size()) * 100;

        return performancePercent;
    }
	
	
}
