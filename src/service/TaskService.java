package service;

import dto.TaskDTO;
import model.Task;
import model.TaskStatus;
import repository.TaskRepository;

public class TaskService {
    private final TaskRepository taskRepository;

    //construtor
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //metodo para criar TASK
    public TaskDTO createTask(TaskDTO input) {
        String tittle = input.getTittle();
        String description = input.getDescription();

        if (tittle == null || tittle == "") {
            throw new IllegalArgumentException("O titulo não pode ser vazio");
        }

        if (description == null || description == "") {
            throw new IllegalArgumentException("A descrição não pode ser vazia");
        }

        Task task = new Task(
                tittle.trim(),
                description.trim()
        );


        Task savedTask = taskRepository.saveTask(task);

        //retorna os valores para a quem fez a requisição
        return new TaskDTO(
                task.getId(),
                task.getTittle(),
                task.getDescription(),
                task.getStatus()
        );

    }
}
