package TaskTrackr.com.TaskTrackr.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class UserProfilePhoto {

    @Id
    private Long id;

    @Lob
    private byte[] photo;
    
    

	public UserProfilePhoto() {
		super();
	}

	public UserProfilePhoto(Long id, byte[] photo) {
		super();
		this.id = id;
		this.photo = photo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public byte[] getPhoto() {
		return photo;
	}

	public void setPhoto(byte[] photo) {
		this.photo = photo;
	}
    
    

   
}
