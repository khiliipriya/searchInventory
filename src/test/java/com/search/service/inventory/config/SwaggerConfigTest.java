package com.search.service.inventory.config;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import io.swagger.v3.oas.models.OpenAPI;

@SpringBootTest
@DisplayName("SwaggerConfig Tests")
public class SwaggerConfigTest {

    @Autowired(required = false)
    private SwaggerConfig swaggerConfig;

    @Test
    @DisplayName("Should create SwaggerConfig bean")
    void testSwaggerConfigCreation() {
        assertNotNull(swaggerConfig);
    }

    @Test
    @DisplayName("Should create customOpenAPI bean")
    void testCustomOpenAPIBean() {
        if (swaggerConfig != null) {
            OpenAPI openAPI = swaggerConfig.customOpenAPI();
            assertNotNull(openAPI);
        }
    }

    @Test
    @DisplayName("Should have API title")
    void testAPITitle() {
        if (swaggerConfig != null) {
            OpenAPI openAPI = swaggerConfig.customOpenAPI();
            assertNotNull(openAPI.getInfo());
            assertEquals("Inventory Management API", openAPI.getInfo().getTitle());
        }
    }

    @Test
    @DisplayName("Should have API version")
    void testAPIVersion() {
        if (swaggerConfig != null) {
            OpenAPI openAPI = swaggerConfig.customOpenAPI();
            assertNotNull(openAPI.getInfo());
            assertEquals("1.0.0", openAPI.getInfo().getVersion());
        }
    }

    @Test
    @DisplayName("Should have API description")
    void testAPIDescription() {
        if (swaggerConfig != null) {
            OpenAPI openAPI = swaggerConfig.customOpenAPI();
            assertNotNull(openAPI.getInfo());
            assertNotNull(openAPI.getInfo().getDescription());
        }
    }

    @Test
    @DisplayName("Should return non-null OpenAPI object")
    void testOpenAPINotNull() {
        if (swaggerConfig != null) {
            OpenAPI openAPI = swaggerConfig.customOpenAPI();
            assertNotNull(openAPI);
        }
    }
}
