package TaskTrackr.com.TaskTrackr.entites;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "REACT_TASK_2")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private boolean status; // true = completed, false = pending

    private LocalDate dateOfCreate;       // When task was assigned/created
    private LocalDate dueDate;            // Expected completion date
    private LocalDate dateOfCompletion;   // Actual date task was completed

    private int priority; // 1 = High, 2 = Medium, 3 = Low

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // No-argument constructor
    public Task() {}

    // All-argument constructor
    public Task(Long id, String title, String description, boolean status,
                LocalDate dateOfCreate, LocalDate dueDate, LocalDate dateOfCompletion,
                int priority, User user) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dateOfCreate = dateOfCreate;
        this.dueDate = dueDate;
        this.dateOfCompletion = dateOfCompletion;
        this.priority = priority;
        this.user = user;
    }

    // Getters and Setters
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
