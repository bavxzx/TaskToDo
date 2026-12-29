package dto;

import model.TaskStatus;

public class TaskDTO {
    private final long id;
    private final String tittle;
    private final String description;
    private final TaskStatus status;

    public TaskDTO(long id, String tittle, String description, TaskStatus status) {
        this.id = id;
        this.tittle = tittle;
        this.description = description;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getTittle() {
        return tittle;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }
}
