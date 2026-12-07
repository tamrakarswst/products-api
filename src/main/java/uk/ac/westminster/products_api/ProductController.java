package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;
    private final JsonMapper jsonMapper;

    public ProductController(ProductService productService, JsonMapper jsonMapper) {
        this.productService = productService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody JsonNode json) {

        Product product;

        if (json.has("downloadUrl") || json.has("fileSizeMB")) {
            product = jsonMapper.convertValue(json, DigitalProduct.class);
        } else if (json.has("weightKg") || json.has("dimensions")) {
            product = jsonMapper.convertValue(json, PhysicalProduct.class);
        } else {
            product = jsonMapper.convertValue(json, Product.class);
        }

        return productService.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}