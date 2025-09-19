package Project.TaskManagement.dto;

import Project.TaskManagement.enums.Priority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskRequest {

    private Long id;

    @NotBlank(message = "Title can not be empty")
    @Size(max = 200,message = "title must be less than 200 characters")
    private String title;

    @Size(max = 500,message = "Description must be less then 500 characters")
    private String description;

    @NotNull(message = "Completed status is required")
    private Boolean completed;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @FutureOrPresent(message = "Due date must be today or in future")
    private LocalDate dueDate;

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public @NotBlank(message = "Title can not be empty") @Size(max = 200, message = "title must be less than 200 characters") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Title can not be empty") @Size(max = 200, message = "title must be less than 200 characters") String title) {
        this.title = title;
    }

    public @Size(max = 500, message = "Description must be less then 500 characters") String getDescription() {
        return description;
    }

    public void setDescription(@Size(max = 500, message = "Description must be less then 500 characters") String description) {
        this.description = description;
    }

    public @NotNull(message = "Completed status is required") Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(@NotNull(message = "Completed status is required") Boolean completed) {
        this.completed = completed;
    }

    public @NotNull(message = "Priority is required") Priority getPriority() {
        return priority;
    }

    public void setPriority(@NotNull(message = "Priority is required") Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(@FutureOrPresent(message = "Due date must be today or in future") LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
