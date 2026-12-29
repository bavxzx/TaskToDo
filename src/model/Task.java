package model;

public class Task {
    private long id;
    private String tittle;
    private String description;
    private TaskStatus status;

    public Task(String tittle, String description) {
        setTittle(tittle);
        setDescription(description);
        setStatus(TaskStatus.PENDENTE);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
