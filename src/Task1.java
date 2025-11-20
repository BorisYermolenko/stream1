import java.util.List;

public class Task1 {

    /*
    Вывести уникальные имена в верхнем регистре, отсортировать алфавитно
     */

    public static void main(String[] args) {
        List<String> names = List.of("anna", "bob", "anna", "kate", "bob");
        names.stream()
                .distinct()
                .map(name -> name.toUpperCase())
                .sorted()
                .forEach(System.out::println);
    }

}
