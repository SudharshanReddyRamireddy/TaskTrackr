package TaskTrackr.com.TaskTrackr.ServiceIMP;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import TaskTrackr.com.TaskTrackr.entites.User;
import TaskTrackr.com.TaskTrackr.entites.UserProfilePhoto;
import TaskTrackr.com.TaskTrackr.repositories.UserProfilePhotoRepository;
import TaskTrackr.com.TaskTrackr.repositories.UserRepository;

//import TaskTrackr.com.TaskTrackr.entites.User;
@Service
public class UserServiceIMP {
	
	@Autowired
    private UserRepository userRepository;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UserProfilePhotoRepository photoRepository;

    
	public User registerUser(User user) {
	    Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
	    if (existingUser.isPresent()) {
	        throw new IllegalArgumentException("User already exists with username: " + user.getUsername());
	    }
	    String encryPassword = passwordEncoder.encode(user.getPassword());
	    user.setPassword(encryPassword);
	    return userRepository.save(user);
	}

    
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found with username: " + username));
    }
    
    
    public User getUserByUserId(Long userId) {
    	
    	return userRepository.findById(userId).orElseThrow(()-> new NoSuchElementException("USER NOT FOUND WITH ID : " + userId));
    }

    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    
    
    
    // update user profile
    public User updateUser(String username, User updatedUser) {
        User existingUser = userRepository.findByUsername(username)
            .orElseThrow(() -> new NoSuchElementException("User not found"));

        existingUser.setCountry(updatedUser.getCountry());
        existingUser.setDateOfBirth(updatedUser.getDateOfBirth());
        existingUser.setEmailId(updatedUser.getEmailId());
        existingUser.setGender(updatedUser.getGender());
        existingUser.setMobileNo(updatedUser.getMobileNo());
        existingUser.setName(updatedUser.getName());
        existingUser.setState(updatedUser.getState());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setCompany(updatedUser.getCompany());
        existingUser.setRole(updatedUser.getRole());

        return userRepository.save(existingUser);
    }
    
    
    
    //password Reset
    public String passwordReset(String username, String oldPassword, String newPassword) throws BadRequestException {
		
    	User user = getUserByUsername(username);
    	if(passwordEncoder.matches(oldPassword, user.getPassword())) {
    		String newEncryPass = passwordEncoder.encode(newPassword);
    		user.setPassword(newEncryPass);
    		userRepository.save(user);
    		return "PASSWORD SUCCESSFULLY UPDATED";
    	}else {
    		throw new BadRequestException("WRONG PASSWORD");
    	}
    	
	}
    
    
    @Transactional
    public String uploadProfilePhoto(String username, MultipartFile file) throws IOException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new NoSuchElementException("User not found"));

        byte[] imageData = file.getBytes();

        UserProfilePhoto photo = new UserProfilePhoto();
        photo.setId(user.getId());
        photo.setPhoto(imageData);
        photoRepository.save(photo);
        return "Photo uploaded successfully";
    }

    @Transactional(readOnly = true)
    public byte[] getUserProfilePhoto(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(()-> new NoSuchElementException("USER NOT FOUND WITH : " + username));
        Optional<UserProfilePhoto> userPhotoEntity =  photoRepository.findById(user.getId());
        return userPhotoEntity.get().getPhoto();
    }
   

}
