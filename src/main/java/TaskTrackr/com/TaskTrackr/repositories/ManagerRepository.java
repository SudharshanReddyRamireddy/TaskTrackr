package TaskTrackr.com.TaskTrackr.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import TaskTrackr.com.TaskTrackr.entites.Manager;

@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long>{
	
	Optional<Manager> findByEmailId(String emailId);
	
	Optional<Manager> findByUsername(String username);

}
