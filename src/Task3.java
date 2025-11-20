import java.util.List;
import java.util.stream.Stream;

public class Task3 {

    /*
    Объединить 2 списка, оставить только уникальные строки, отсортировать по длине, вывести на экран
     */

    public static void main(String[] args) {
        List<String> list1 = List.of("java", "python", "java");
        List<String> list2 = List.of("go", "python", "kotlin");

        Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .sorted((word1, word2) -> Integer.compare(word1.length(), word2.length()))
                .forEach(System.out::println);
    }
}
