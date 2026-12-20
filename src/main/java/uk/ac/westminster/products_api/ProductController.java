package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final ProductFactory productFactory;

    public ProductController(ProductService productService, ProductFactory productFactory) {
        this.productService = productService;
        this.productFactory = productFactory;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product in the catalogue.")
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found if no product has this id.")
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(summary = "Add a new product",
            description = "Saves a new product and returns it with its new ID. Responds 201 Created on success.")
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody JsonNode json) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.addProduct(productFactory.create(json)));
    }

    @Operation(summary = "Delete a product by ID",
            description = "Removes one product. Responds 204 No Content on success, "
                    + "or 404 Not Found if no product has this id.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Search products by name",
            description = "Returns products whose name contains the given text. Matching is case-sensitive.")
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}