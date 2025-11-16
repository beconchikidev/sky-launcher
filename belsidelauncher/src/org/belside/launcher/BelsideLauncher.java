package org.belside.launcher;

import org.belside.launcher.ui.MainWindow;
import javax.swing.*;

public class BelsideLauncher {
    public static void main(String[] args) {
        // Простая версия без LookAndFeel
        SwingUtilities.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}