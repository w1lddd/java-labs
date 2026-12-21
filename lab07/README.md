# Лабораторная работа 7. Лямбды и Stream API

[Условие](../assignments/lab07-stream-api.md)

`StringProcessor` пропускает пустые строки, переводит слова в верхний регистр и сортирует по длине, затем по алфавиту. Результат из задания — `[API, GIT, JAVA, MAVEN]`.

## Результаты `DataAnalytics` для трёх записей из [Demo](src/main/java/edu/course/lab07/Demo.java)

| Операция | Результат |
| --- | --- |
| Фильтр по `READY` | S-103, S-101 |
| Нормализация и сортировка меток | cat, cat, dog |
| Число записей по источникам | camera-1 — 2, sensor-1 — 1 |
| Максимум по числу признаков | S-103 (128) |
| Сортировка по числу признаков и ID | S-101, S-102, S-103 |

## Запуск из корня проекта

```bash
./mvnw -pl lab07 test
java -cp lab07/target/classes edu.course.lab07.Demo
```
