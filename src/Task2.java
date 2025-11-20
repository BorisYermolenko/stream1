import java.util.List;

public class Task2 {

    /*
    Оставить только уникальные положительные, затем найти их сумму
     */

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, -3, 4, 1, 4, 10, 10, -1, -2, -4);

        int sum = numbers.stream()
                .distinct()
                .filter(number -> number > 0)
                .reduce(Integer::sum).get();
        System.out.println(sum);
    }

}
