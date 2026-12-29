package repository;

import model.Task;

import java.util.ArrayList;

public class TaskRepository {

    private final ArrayList<Task> tasks = new ArrayList<Task>();
    private int nextId = 1;

    //salva a task na lista TASKS (banco de dados em memória)
    public Task saveTask(Task task) {
                task.setId(nextId);
                nextId++;

                tasks.add(task);
                return task;
    }
}
