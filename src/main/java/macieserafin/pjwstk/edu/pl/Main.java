package macieserafin.pjwstk.edu.pl;


import macieserafin.pjwstk.edu.pl.task.TaskManager;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TaskManager manager = new TaskManager();
            TaskAppFrame frame = new TaskAppFrame(manager);
            frame.setVisible(true);
        });

    }
}