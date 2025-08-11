package TaskTrackr.com.TaskTrackr.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import TaskTrackr.com.TaskTrackr.entites.UserProfilePhoto;



@Repository
public interface UserProfilePhotoRepository extends JpaRepository<UserProfilePhoto, Long> {
}
