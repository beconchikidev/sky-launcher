package org.belside.launcher.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;

public class LoginPanel extends JPanel {
    private final MainWindow window;
    private JTextField usernameField;

    public LoginPanel(MainWindow window) {
        this.window = window;
        setOpaque(false);
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());

        // Основная панель входа
        JPanel loginCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Полупрозрачная темная панель
                g2d.setColor(new Color(30, 30, 40, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                // Светлая обводка
                g2d.setColor(new Color(100, 100, 200, 100));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 25, 25);
            }
        };
        loginCard.setLayout(new GridBagLayout());
        loginCard.setPreferredSize(new Dimension(400, 500));
        loginCard.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 30, 15, 30);

        // Заголовок
        JLabel titleLabel = new JLabel("BELSiDE", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(100, 150, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(40, 30, 30, 30);
        loginCard.add(titleLabel, gbc);

        // Подзаголовок
        JLabel subtitleLabel = new JLabel("LAUNCHER", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(150, 150, 200));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 30, 40, 30);
        loginCard.add(subtitleLabel, gbc);

        // Поле ввода ника
        JLabel usernameLabel = new JLabel("НИКНЕЙМ:");
        usernameLabel.setForeground(new Color(200, 200, 220));
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 30, 5, 10);
        loginCard.add(usernameLabel, gbc);

        usernameField = createModernTextField();
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 10, 5, 30);
        loginCard.add(usernameField, gbc);

        // Кнопка входа
        JButton loginButton = createModernButton("🚀 НАЧАТЬ ИГРУ", new Color(80, 140, 255));
        loginButton.addActionListener(this::onLogin);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 30, 10, 30);
        loginCard.add(loginButton, gbc);

        // Кнопка настроек
        JButton settingsButton = createModernButton("⚙️ НАСТРОЙКИ", new Color(60, 60, 80));
        settingsButton.setForeground(new Color(180, 180, 200));
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 30, 40, 30);
        loginCard.add(settingsButton, gbc);

        add(loginCard);
    }

    private JTextField createModernTextField() {
        return new JTextField(15) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Фон поля
                g2d.setColor(new Color(50, 50, 70));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

                // Обводка
                g2d.setColor(new Color(100, 150, 255));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);

                super.paintComponent(g);
            }
        };
    }

    private JButton createModernButton(String text, Color bgColor) {
        return new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2d.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(bgColor.brighter());
                } else {
                    g2d.setColor(bgColor);
                }

                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                // Текст
                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont().deriveFont(Font.BOLD, 14));
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2d.drawString(getText(), x, y);
            }

            @Override
            public void setContentAreaFilled(boolean b) {
                super.setContentAreaFilled(false);
            }

            @Override
            public void setBorderPainted(boolean b) {
                super.setBorderPainted(false);
            }
        };
    }

    private void onLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            // Анимация ошибки
            usernameField.setBackground(new Color(255, 100, 100, 100));
            Timer timer = new Timer(500, evt -> {
                usernameField.setBackground(new Color(50, 50, 70));
            });
            timer.setRepeats(false);
            timer.start();
            return;
        }

        // Плавный переход на главный экран
        Timer timer = new Timer(50, null);
        timer.addActionListener(evt -> {
            window.showMainScreen();
        });
        timer.setRepeats(false);
        timer.start();
    }
}