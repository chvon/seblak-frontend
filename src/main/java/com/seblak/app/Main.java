package com.seblak.app;

import com.seblak.app.controller.SeblakController;
import com.seblak.app.view.MainView;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SeblakController controller = new SeblakController();
            MainView view = new MainView(controller);
            view.setVisible(true);
        });
    }
}