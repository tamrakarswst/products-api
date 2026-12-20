package uk.ac.westminster.products_api;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@Component
public class ProductFactory {

    private final JsonMapper jsonMapper;

    public ProductFactory(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public Product create(JsonNode json) {
        if (json.has("downloadUrl") || json.has("fileSizeMB")) {
            return jsonMapper.convertValue(json, DigitalProduct.class);
        }
        if (json.has("weightKg") || json.has("dimensions")) {
            return jsonMapper.convertValue(json, PhysicalProduct.class);
        }
        return jsonMapper.convertValue(json, Product.class);
    }
}