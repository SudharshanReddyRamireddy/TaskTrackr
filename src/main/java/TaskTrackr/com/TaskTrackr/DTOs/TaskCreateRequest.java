package TaskTrackr.com.TaskTrackr.DTOs;

import java.time.LocalDate;


public class TaskCreateRequest {
	
	
	
    

    private String title;
    private String description;

    private boolean status; // true = completed, false = pending

    private LocalDate dateOfCreate;       // When task was assigned/created
    private LocalDate dueDate;            // Expected completion date
    private LocalDate dateOfCompletion;   // Actual date task was completed

    private int priority; // 1 = High, 2 = Medium, 3 = Low
    
    private Long userId;
    
    
    
    

	public TaskCreateRequest() {
		super();
	}


	public TaskCreateRequest( String title, String description, boolean status, LocalDate dateOfCreate,
			LocalDate dueDate, LocalDate dateOfCompletion, int priority, Long userId) {
		super();
		
		this.title = title;
		this.description = description;
		this.status = status;
		this.dateOfCreate = dateOfCreate;
		this.dueDate = dueDate;
		this.dateOfCompletion = dateOfCompletion;
		this.priority = priority;
		this.userId = userId;
	}


	


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public boolean isStatus() {
		return status;
	}


	public void setStatus(boolean status) {
		this.status = status;
	}


	public LocalDate getDateOfCreate() {
		return dateOfCreate;
	}


	public void setDateOfCreate(LocalDate dateOfCreate) {
		this.dateOfCreate = dateOfCreate;
	}


	public LocalDate getDueDate() {
		return dueDate;
	}


	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}


	public LocalDate getDateOfCompletion() {
		return dateOfCompletion;
	}


	public void setDateOfCompletion(LocalDate dateOfCompletion) {
		this.dateOfCompletion = dateOfCompletion;
	}


	public int getPriority() {
		return priority;
	}


	public void setPriority(int priority) {
		this.priority = priority;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}
    
    

   
   

    

}
