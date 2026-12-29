package dto;

public class CreateTaskDTO {
    private final String tittle;
    private final String description;

    public CreateTaskDTO(String tittle, String description) {
        this.tittle = tittle;
        this.description = description;
    }

    public String getTittle() {
        return tittle;
    }

    public String getDescription() {
        return description;
    }
}
