# Лабораторная работа 4. Контракты `equals`, `hashCode` и `HashMap`

[Условие](../assignments/lab04-hash-table.md)

Для `Book` равенство определяет ISBN. Для `SampleId` — имя набора и номер наблюдения. В обоих классах `equals` и `hashCode` используют одни и те же неизменяемые поля.

В `SampleRegistry` повторная запись по равному ключу заменяет значение. Ключи `("Aa", 1)` и `("BB", 1)` имеют один хеш-код `65473`, но разные имена. В карте остаются две записи.

В [MutableKeyTest](src/test/java/edu/course/lab04/MutableKeyTest.java) после смены номера с 1 на 2 поиск возвращает `null`, хотя размер карты по-прежнему равен 1.

## Запуск из корня проекта

```bash
./mvnw -pl lab04 test
java -cp lab04/target/classes edu.course.lab04.Demo
```
