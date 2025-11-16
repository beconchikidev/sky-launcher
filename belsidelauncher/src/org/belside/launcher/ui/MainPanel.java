package org.belside.launcher.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainPanel extends JPanel {
    private final MainWindow window;
    private String currentTab = "SETTINGS";

    // ДИНАМИЧЕСКИЕ ДАННЫЕ
    private String username = "SkyPlayer_123";
    private String status = "Online";
    private String ramInfo = "RAM: " + (Runtime.getRuntime().maxMemory() / 1024 / 1024) + "MB";
    private int modsCount = 4;

    // НАСТРОЙКИ MINECRAFT
    private int allocatedRAM = 4096;
    private String screenResolution;
    private boolean fullscreen = false;

    // РАЗРЕШЕНИЕ ЭКРАНА ПОЛЬЗОВАТЕЛЯ
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final int userScreenWidth = screenSize.width;
    private final int userScreenHeight = screenSize.height;

    public MainPanel(MainWindow window) {
        this.window = window;

        // Автоматически устанавливаем максимальное разрешение пользователя
        this.screenResolution = userScreenWidth + "x" + userScreenHeight;

        setOpaque(false);
        setLayout(new BorderLayout());
        initializeUI();
    }

    // ... (остальные методы остаются такими же до createSettingsContent)

    private JPanel createSettingsContent() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel title = new JLabel("НАСТРОЙКИ MINECRAFT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(70, 130, 255));

        // УПРОЩЕННЫЙ список настроек
        JPanel settingsList = new JPanel();
        settingsList.setLayout(new BoxLayout(settingsList, BoxLayout.Y_AXIS));
        settingsList.setOpaque(false);
        settingsList.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Информация о мониторе
        addMonitorInfo(settingsList);

        // Настройка памяти
        addSimpleRAMSetting(settingsList);

        // Настройка разрешения
        addResolutionSetting(settingsList);

        // Настройка полноэкранного режима
        addFullscreenSetting(settingsList);

        JScrollPane scrollPane = new JScrollPane(settingsList);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void addMonitorInfo(JPanel parent) {
        JPanel item = new JPanel(new BorderLayout());
        item.setOpaque(false);
        item.setMaximumSize(new Dimension(500, 50));
        item.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel monitorLabel = new JLabel("ВАШ МОНИТОР");
        monitorLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        monitorLabel.setForeground(new Color(60, 60, 80));

        JLabel resolutionLabel = new JLabel("Максимальное разрешение: " + userScreenWidth + "×" + userScreenHeight);
        resolutionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        resolutionLabel.setForeground(new Color(100, 100, 120));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.add(monitorLabel);
        infoPanel.add(resolutionLabel);

        item.add(infoPanel, BorderLayout.WEST);
        parent.add(item);

        addSeparator(parent);
    }

    private void addResolutionSetting(JPanel parent) {
        JPanel item = new JPanel(new BorderLayout());
        item.setOpaque(false);
        item.setMaximumSize(new Dimension(500, 80));
        item.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel nameLabel = new JLabel("РАЗРЕШЕНИЕ ИГРЫ");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(60, 60, 80));

        // АВТОМАТИЧЕСКИЙ ВЫБОР РАЗРЕШЕНИЙ на основе экрана пользователя
        String[] availableResolutions = generateAvailableResolutions();

        JComboBox<String> resolutionBox = new JComboBox<>(availableResolutions);
        resolutionBox.setSelectedItem(screenResolution);
        resolutionBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        resolutionBox.setBackground(Color.WHITE);
        resolutionBox.setPreferredSize(new Dimension(180, 35));

        resolutionBox.addActionListener(e -> {
            screenResolution = (String) resolutionBox.getSelectedItem();
        });

        JLabel hintLabel = new JLabel("Рекомендуется: " + getRecommendedResolution());
        hintLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        hintLabel.setForeground(new Color(80, 130, 255));

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setOpaque(false);
        controlPanel.add(resolutionBox);
        controlPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        controlPanel.add(hintLabel);

        item.add(nameLabel, BorderLayout.WEST);
        item.add(controlPanel, BorderLayout.EAST);
        parent.add(item);

        addSeparator(parent);
    }

    // ГЕНЕРАЦИЯ ДОСТУПНЫХ РАЗРЕШЕНИЙ на основе экрана пользователя
    private String[] generateAvailableResolutions() {
        // Стандартные разрешения, которые не превышают экран пользователя
        java.util.List<String> resolutions = new java.util.ArrayList<>();

        // Добавляем стандартные разрешения, которые меньше или равны экрану пользователя
        addResolutionIfFits(resolutions, 1280, 720);
        addResolutionIfFits(resolutions, 1366, 768);
        addResolutionIfFits(resolutions, 1600, 900);
        addResolutionIfFits(resolutions, 1920, 1080);
        addResolutionIfFits(resolutions, 2560, 1440);
        addResolutionIfFits(resolutions, 3840, 2160);

        // Всегда добавляем родное разрешение пользователя
        String nativeResolution = userScreenWidth + "x" + userScreenHeight;
        if (!resolutions.contains(nativeResolution)) {
            resolutions.add(nativeResolution);
        }

        return resolutions.toArray(new String[0]);
    }

    private void addResolutionIfFits(java.util.List<String> resolutions, int width, int height) {
        if (width <= userScreenWidth && height <= userScreenHeight) {
            resolutions.add(width + "x" + height);
        }
    }

    private String getRecommendedResolution() {
        // Рекомендуем либо родное разрешение, либо 1920x1080 если оно влазит
        if (userScreenWidth >= 1920 && userScreenHeight >= 1080) {
            return "1920x1080";
        } else {
            return userScreenWidth + "x" + userScreenHeight;
        }
    }

    // ... (остальные методы БЕЗ ИЗМЕНЕНИЙ)

    private void addSimpleRAMSetting(JPanel parent) {
        JPanel item = new JPanel(new BorderLayout());
        item.setOpaque(false);
        item.setMaximumSize(new Dimension(500, 70));
        item.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel nameLabel = new JLabel("ПАМЯТЬ ДЛЯ MINECRAFT");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(60, 60, 80));

        // ПРОСТОЙ выбор памяти кнопками
        JPanel ramButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        ramButtonsPanel.setOpaque(false);

        String[] ramOptions = {"2 GB", "4 GB", "6 GB", "8 GB", "12 GB", "16 GB"};
        ButtonGroup ramGroup = new ButtonGroup();

        for (String ramOption : ramOptions) {
            JRadioButton ramButton = new JRadioButton(ramOption);
            ramButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            ramButton.setBackground(new Color(250, 250, 255));
            ramButton.setOpaque(true);

            if (ramOption.equals((allocatedRAM / 1024) + " GB")) {
                ramButton.setSelected(true);
            }

            ramButton.addActionListener(e -> {
                String selectedRam = ramButton.getText().replace(" GB", "");
                allocatedRAM = Integer.parseInt(selectedRam) * 1024;
                updateSystemInfo();
            });

            ramGroup.add(ramButton);
            ramButtonsPanel.add(ramButton);
        }

        JLabel currentLabel = new JLabel("Текущее: " + (allocatedRAM / 1024) + " GB");
        currentLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        currentLabel.setForeground(new Color(70, 130, 255));

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setOpaque(false);
        controlPanel.add(ramButtonsPanel);
        controlPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        controlPanel.add(currentLabel);

        item.add(nameLabel, BorderLayout.NORTH);
        item.add(controlPanel, BorderLayout.CENTER);
        parent.add(item);

        addSeparator(parent);
    }

    private void addFullscreenSetting(JPanel parent) {
        JPanel item = new JPanel(new BorderLayout());
        item.setOpaque(false);
        item.setMaximumSize(new Dimension(500, 50));
        item.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel nameLabel = new JLabel("ПОЛНОЭКРАННЫЙ РЕЖИМ");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(new Color(60, 60, 80));

        JCheckBox fullscreenCheckbox = new JCheckBox("Включить полноэкранный режим");
        fullscreenCheckbox.setSelected(fullscreen);
        fullscreenCheckbox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        fullscreenCheckbox.setBackground(new Color(250, 250, 255));
        fullscreenCheckbox.setOpaque(true);
        fullscreenCheckbox.addActionListener(e -> {
            fullscreen = fullscreenCheckbox.isSelected();
        });

        item.add(nameLabel, BorderLayout.WEST);
        item.add(fullscreenCheckbox, BorderLayout.EAST);
        parent.add(item);
    }

    private void addSeparator(JPanel parent) {
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(220, 220, 230));
        separator.setMaximumSize(new Dimension(500, 1));
        parent.add(separator);
    }

    private void updateSystemInfo() {
        ramInfo = "RAM: " + (allocatedRAM / 1024) + "GB";
        // ПЕРЕРИСОВЫВАЕМ ТОЛЬКО ВЕРХНЮЮ ПАНЕЛЬ
        Component[] components = getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                if (panel.getComponentCount() > 0 && panel.getComponent(0) instanceof JPanel) {
                    panel.repaint();
                    break;
                }
            }
        }
    }

    // ... (все остальные методы БЕЗ ИЗМЕНЕНИЙ из предыдущей версии)
}