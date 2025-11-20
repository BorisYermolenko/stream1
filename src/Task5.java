import java.util.List;
import java.util.Objects;

public class Task5 {

    /*
    Дан список товаров, где названия могут повторяться.
    Найти уникальные товары по названию, выбрать те у которых цена > 100
    вывести названия товаров
     */

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("bread", 500),
                new Product("beer", 50),
                new Product("bread", 200),
                new Product("milk", 200),
                new Product("tea", 80)
        );

        products.stream()
                .filter(product -> product.getPrice() > 100)
                .map(product -> product.getName())
                .distinct()
                .forEach(System.out::println);
    }

}


class Product {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(price, product.price) == 0 && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
