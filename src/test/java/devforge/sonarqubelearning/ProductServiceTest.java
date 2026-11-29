package devforge.sonarqubelearning;

import devforge.sonarqubelearning.model.Product;
import devforge.sonarqubelearning.service.ProductService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldReturnAllProducts() {
        List<Product> products = productService.findAll();

        assertEquals(3, products.size());
    }

    @Test
    void shouldFindProductById() {
        Optional<Product> product = productService.findById(1L);

        assertTrue(product.isPresent());
        assertEquals(
                "Mechanical Keyboard",
                product.get().name()
        );
    }

    @Test
    void shouldReturnEmptyWhenProductDoesNotExist() {
        Optional<Product> product = productService.findById(100L);

        assertTrue(product.isEmpty());
    }

    @Test
    void shouldFindProductsByCategory() {
        List<Product> products = productService.findByCategory("Electronics");

        assertEquals(3, products.size());
    }
}
