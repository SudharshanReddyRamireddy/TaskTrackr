package TaskTrackr.com.TaskTrackr.entites;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.persistence.*;

@Entity
@Table(name = "REACT_USER_2") // Avoid special characters like '-' in table names
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
    private Long id;

    private String username;  
    private String password;  
   
//    @Lob  // For storing image as BLOB  
//    private byte[] photo;
//    
    private String name;
    private String company;
    private String role;
    private String address;
    private String emailId;
    private String mobileNo;
    private String gender;
    private LocalDate dateOfBirth;
    private String state;
    private String country;
    
    @ManyToOne
    @JoinColumn(name = "manager_id")
    @Hidden
    private Manager manager;


    // No-argument constructor
    public User() {}


	public User(Long id, String username, String password, String name, String company, String role, String address,
			String emailId, String mobileNo, String gender, LocalDate dateOfBirth, String state, String country,
			Manager manager) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.name = name;
		this.company = company;
		this.role = role;
		this.address = address;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.state = state;
		this.country = country;
		this.manager = manager;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getEmailId() {
		return emailId;
	}



	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}



	public String getMobileNo() {
		return mobileNo;
	}



	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}



	public String getGender() {
		return gender;
	}



	public void setGender(String gender) {
		this.gender = gender;
	}



	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}



	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}



	public String getState() {
		return state;
	}



	public void setState(String state) {
		this.state = state;
	}



	public String getCountry() {
		return country;
	}



	public void setCountry(String country) {
		this.country = country;
	}



	public String getCompany() {
		return company;
	}



	public void setCompany(String company) {
		this.company = company;
	}



	public String getRole() {
		return role;
	}



	public void setRole(String role) {
		this.role = role;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}


	public Manager getManager() {
		return manager;
	}


	public void setManager(Manager manager) {
		this.manager = manager;
	}


//	public byte[] getPhoto() {
//		return photo;
//	}
//
//
//	public void setPhoto(byte[] photo) {
//		this.photo = photo;
//	}
   
}
