# Dependency Graph Visualizer - Этап 1

## Описание проекта

Инструмент для визуализации графа зависимостей пакетов. На данном этапе реализовано минимальное CLI-приложение с конфигурируемыми параметрами.

## Сборка и запуск
```bash
javac *.java
java DependencyVisualizer -name "my-package" -path "./repositories" -mode local -version "2.1.0" -help