package TaskTrackr.com.TaskTrackr.controllers;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import TaskTrackr.com.TaskTrackr.DTOs.LoginRequest;
import TaskTrackr.com.TaskTrackr.DTOs.PasswordResetRequest;
import TaskTrackr.com.TaskTrackr.ServiceIMP.UserServiceIMP;
import TaskTrackr.com.TaskTrackr.entites.User;
import io.jsonwebtoken.io.IOException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin
@RequestMapping("api/users")
public class UserController {

	@Autowired
	private UserServiceIMP userService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
		User user = userService.getUserByUsername(loginRequest.getUsername());
		if (user == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
		}

		boolean match = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
		if (!match) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
		}

		// You can return user data here (omit password) or a session token
		return ResponseEntity.ok(user);
	}
	
	
	

	// Register a new user
	@Hidden
	@PostMapping("/register")
	public User registerUser(@RequestBody User user) {
		return userService.registerUser(user);
	}
	
	
	

	// Get a user by username
	@GetMapping("/{username}")
	public User getUserByUsername(@PathVariable String username) {
		return userService.getUserByUsername(username);
	}
	
	
	//Get a User by userId
	@GetMapping("/member/{id}")
	public ResponseEntity<Object> getUserByUserId(@PathVariable("id") Long userId) {
		
		try {
			
			return ResponseEntity.status(HttpStatus.OK).body(userService.getUserByUserId(userId));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

	// Get all users
	@GetMapping("/all")
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@PutMapping("/update/{username}")
	public User updateProfile(@PathVariable String username, @RequestBody User updatedUser) {
		return userService.updateUser(username, updatedUser);
	}

	
	
	// password reset
	@PostMapping("/reset-password/{username}")
	public ResponseEntity<String> resetPassword(@PathVariable String username,@RequestBody PasswordResetRequest request) {
		
		try {
			String statue = userService.passwordReset(username, request.getOldPassword(), request.getNewPassword());
			return ResponseEntity.status(HttpStatus.OK).body(statue);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
	
	@PostMapping(
		    value = "/{username}/upload-photo",
		    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
		)
		@Operation(summary = "Upload photo")
		public ResponseEntity<String> uploadPhoto(
		    @PathVariable("username") String username,
		    @RequestPart("file") MultipartFile file  // <-- THIS IS THE KEY CHANGE
		) throws IOException, BadRequestException {
		    try {
		        return ResponseEntity.ok(userService.uploadProfilePhoto(username, file));
		    } catch (Exception e) {
		        throw new BadRequestException("ERROR: " + e.getMessage());
		    }
		}


	
	
	
	// get user profile photo by username
	@GetMapping("/{username}/photo")
	public ResponseEntity<byte[]> getProfilePhotoByUsername(@PathVariable("username") String username) throws BadRequestException{
		try {
			return ResponseEntity.status(HttpStatus.OK).body(userService.getUserProfilePhoto(username));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
		
		
	}
	
	
}
