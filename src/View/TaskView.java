package View;

import dto.CreateTaskDTO;
import dto.TaskDTO;
import model.Task;

import java.util.Scanner;

public class TaskView {
    private final Scanner input;

    public TaskView(Scanner input) {
        this.input = input;
    }

    public CreateTaskDTO readCreateTask() {
        System.out.print("Enter task name: ");
        String name = input.nextLine();

        System.out.print("Enter task description: ");
        String description = input.nextLine();

        return new CreateTaskDTO(name, description);
    }

    public void showCreatedTask(TaskDTO task) {
        System.out.println("\nTarefa criada!");
        System.out.println("ID: " + task.getId());
        System.out.println("Título: " + task.getTittle());
        System.out.println("Descrição: " + task.getTittle());
        System.out.println("Status: " + task.getTittle());
    }

    public void showError(String message) {
        System.out.println("Erro: " + message);
    }
}