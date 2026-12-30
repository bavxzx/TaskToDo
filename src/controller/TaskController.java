package controller;

import View.TaskView;
import service.TaskService;
import dto.TaskDTO;
import dto.CreateTaskDTO;

public class TaskController {
    private final TaskService taskService;
    private final TaskView taskView;

    public TaskController(TaskService taskService, TaskView taskView) {
        this.taskService = taskService;
        this.taskView = taskView;
    }

    public void createTask() {
        CreateTaskDTO input = taskView.readCreateTask();
    }

}
