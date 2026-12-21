package edu.course.lab04;

public class Demo {
    public static void main(String[] args) {
        SampleRegistry registry = new SampleRegistry();
        SampleId first = new SampleId("images", 7);
        SampleId second = new SampleId("images", 7);

        System.out.println("1. Два ключа для одного наблюдения images, номер 7");
        System.out.println("first == second → " + (first == second));
        System.out.println("first.equals(second) → " + first.equals(second));
        registry.put(first, new DataSample("cat"));
        System.out.println("По второму ключу нашли " + registry.get(second).getLabel());

        System.out.println("2. Замена и удаление");
        registry.put(second, new DataSample("dog"));
        System.out.println("По первому ключу теперь " + registry.get(first).getLabel());
        System.out.println("Записей после замены " + registry.size());
        registry.remove(first);
        System.out.println("Есть ли запись после удаления? " + registry.containsKey(second));

        System.out.println("3. Коллизия двух разных ключей");
        SampleId a = new SampleId("Aa", 1);
        SampleId b = new SampleId("BB", 1);
        System.out.println("Хеш-коды " + a.hashCode() + " и " + b.hashCode());
        System.out.println("a.equals(b) → " + a.equals(b));
        registry.put(a, new DataSample("cat"));
        registry.put(b, new DataSample("dog"));
        System.out.println("Aa, 1 → " + registry.get(a).getLabel());
        System.out.println("BB, 1 → " + registry.get(b).getLabel());
        System.out.println("Записей после коллизии " + registry.size());
    }
}
