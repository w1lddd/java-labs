# Лабораторная работа 3. Интерфейсы и полиморфизм

[Условие](../assignments/lab03-polymorphism.md)

`PriceCalculator` принимает правило скидки, а `FeatureProcessor` — способ нормализации. Оба получают реализацию через конструктор.

Для вектора `[10, 20, 30]` метод `process` возвращает новый массив.

- `MinMaxNormalization` даёт `[0, 0.5, 1]` по формуле `(x - min) / (max - min)`. Если все числа равны, результат состоит из нулей.
- `MeanCenteringNormalization` вычитает среднее и даёт `[-10, 0, 10]`.

## Запуск из корня проекта

```bash
./mvnw -pl lab03 test
java -cp lab03/target/classes edu.course.lab03.Demo
```
