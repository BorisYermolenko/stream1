import java.util.List;

public class Task4 {

    /*
    Получить длины строк,
    удалить дубликаты,
    отсортировать по возрастанию и вывести
     */

    public static void main(String[] args) {
        List<String> words = List.of("hi", "hello", "world", "hi", "code");

        words.stream()
                .map(word -> word.length())
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }

}
