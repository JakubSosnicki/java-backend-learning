import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InventoryAnalyzer {

    private final List<Product> products;

    public InventoryAnalyzer(List<Product> products) {
        this.products = products;
    }

    List<Product> findLowStock() {
        return products.stream()
                .filter(product -> product.getStock() < product.getMinStock())
                .toList();
    }

    Map<String, List<Product>> groupByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }

    Map<String, Integer> countProductsByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));
    }

    List<String> generateRestockReport() {
        return products.stream()
                .filter(product -> product.getStock() < product.getMinStock())
                .sorted(Comparator.comparing(Product::getName))
                .map(product -> product.getName() + ": order " + (product.getMinStock() - product.getStock()) + " pcs.")
                .toList();

    }
}
