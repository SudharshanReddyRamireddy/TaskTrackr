package TaskTrackr.com.TaskTrackr.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import TaskTrackr.com.TaskTrackr.entites.Task;
import TaskTrackr.com.TaskTrackr.entites.User;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>{
	List<Task> findByUserIdAndDateOfCreate(Long userId, LocalDate date);

	List<Task> findByUserId(Long userId);
	
	List<Task> findByUser(User user);
	
	List<Task> findByUserIdAndDueDate(Long userId, LocalDate dueDate);
}
