@echo off
chcp 65001
echo Sky Launcher - Компиляция...
cd src

javac org/belside/launcher/BelsideLauncher.java
javac org/belside/launcher/ui/MainWindow.java
javac org/belside/launcher/ui/MainPanel.java

echo Запуск...
java org.belside.launcher.BelsideLauncher
pause