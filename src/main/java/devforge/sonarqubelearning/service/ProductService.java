
package devforge.sonarqubelearning.service;

import devforge.sonarqubelearning.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(
                    1L,
                    "Mechanical Keyboard",
                    new BigDecimal("120.00"),
                    "Electronics"
            ),
            new Product(
                    2L,
                    "Wireless Mouse",
                    new BigDecimal("45.00"),
                    "Electronics"
            ),
            new Product(
                    3L,
                    "Monitor",
                    new BigDecimal("350.00"),
                    "Electronics"
            )
    );

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(product -> product.id().equals(id))
                .findFirst();
    }

    public List<Product> findByCategory(String category) {
        return products.stream()
                .filter(product ->
                        product.category().equals(category)
                )
                .toList();
    }
}
