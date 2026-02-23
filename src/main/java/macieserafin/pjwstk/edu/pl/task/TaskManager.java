package macieserafin.pjwstk.edu.pl.task;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class TaskManager {
    private List<Task> tasks = new ArrayList<Task>();

    public TaskManager() {}


    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void removeManyTask(Predicate<Task> predicate) {
        tasks.removeIf(predicate);
    }

    public List<Task> findTasks(Predicate<Task> predicate) {
        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (predicate.test(task)) {
                result.add(task);
            }
        }
        return result;
    }

}
