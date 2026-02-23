package macieserafin.pjwstk.edu.pl.task;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class TaskPrinter {

    public void print(List<Task> tasks) {
        print(tasks, task -> true);
    }

    public void print(List<Task> tasks, Predicate<Task> predicate) {
        for (Task task : tasks) {
            if (predicate.test(task)) {
                System.out.println(task);
            }
        }
    }

}

