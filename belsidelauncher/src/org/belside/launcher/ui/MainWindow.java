package org.belside.launcher.ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    public MainWindow() {
        initializeWindow();
        initializeComponents();
    }

    private void initializeWindow() {
        setTitle("Sky Launcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        // УБИРАЕМ setUndecorated - оставляем стандартные рамки
        // setUndecorated(true);
        // setBackground(new Color(0, 0, 0, 0));
    }

    private void initializeComponents() {
        // Основная панель с крутым градиентом
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Крутой градиент от темно-синего к фиолетовому
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(10, 20, 40),
                        getWidth(), getHeight(), new Color(45, 30, 80)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight()); // УБИРАЕМ fillRoundRect
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Добавляем основной контент
        MainPanel mainContent = new MainPanel(this);
        mainPanel.add(mainContent, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }
}