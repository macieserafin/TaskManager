package macieserafin.pjwstk.edu.pl;

import macieserafin.pjwstk.edu.pl.task.Task;
import macieserafin.pjwstk.edu.pl.task.TaskManager;

import javax.swing.*;
import java.awt.*;

public class TaskAppFrame extends JFrame {

    private final TaskManager taskManager;

    private final DefaultListModel<Task> listModel = new DefaultListModel<>();
    private final JList<Task> taskList = new JList<>(listModel);

    public TaskAppFrame(TaskManager taskManager) {
        this.taskManager = taskManager;

        setTitle("ToDo App");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(taskList);


        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");

        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);


        refreshList();
    }


    private void addTask() {
        String name = JOptionPane.showInputDialog(this, "Task name:");

        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Task name cannot be empty!");
            return;
        }

        String description = JOptionPane.showInputDialog(this, "Task description:");

        if (description == null) description = "";

        int priority = askInt("Task priority (1-5):", 1, 5);

        if (priority == -1) {
            JOptionPane.showMessageDialog(this, "Task creation cancelled.");
            return;
        }

        Task newTask = Task.builder()
                .name(name)
                .description(description)
                .priority(priority)
                .build();

        taskManager.addTask(newTask);
        refreshList();
    }

    private void deleteTask() {
        Task selected = taskList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a task first!");
            return;
        }

        taskManager.removeTask(selected);
        refreshList();
    }


    private void refreshList() {
        listModel.clear();

        for (Task task : taskManager.getTasks()) {
            listModel.addElement(task);
        }
    }

    private int askInt(String message, int min, int max) {

        while (true) {

            String input = JOptionPane.showInputDialog(this, message);


            if (input == null) {
                return -1;
            }

            input = input.trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Value cannot be empty!");
                continue;
            }

            try {
                int value = Integer.parseInt(input);

                if (value < min || value > max) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Value must be between " + min + " and " + max
                    );
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!");
            }
        }
    }
}
