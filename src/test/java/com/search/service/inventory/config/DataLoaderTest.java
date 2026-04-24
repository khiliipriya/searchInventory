package com.search.service.inventory.config;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("DataLoader Tests")
public class DataLoaderTest {

    private DataLoader dataLoader;

    @Test
    @DisplayName("Should create DataLoader instance")
    void testDataLoaderCreation() {
        dataLoader = new DataLoader();
        assertNotNull(dataLoader);
    }

    @Test
    @DisplayName("Should implement CommandLineRunner")
    void testImplementsCommandLineRunner() {
        dataLoader = new DataLoader();
        assertTrue(dataLoader instanceof org.springframework.boot.CommandLineRunner);
    }

    @Test
    @DisplayName("Should not throw exception on run")
    void testRunMethodExecution() throws Exception {
        dataLoader = new DataLoader();
        assertDoesNotThrow(() -> {
            dataLoader.run();
        });
    }

    @Test
    @DisplayName("Should handle null arguments in run method")
    void testRunWithNullArgs() throws Exception {
        dataLoader = new DataLoader();
        assertDoesNotThrow(() -> {
            dataLoader.run(null);
        });
    }

    @Test
    @DisplayName("Should handle empty arguments array")
    void testRunWithEmptyArgs() throws Exception {
        dataLoader = new DataLoader();
        assertDoesNotThrow(() -> {
            dataLoader.run(new String[]{});
        });
    }

    @Test
    @DisplayName("Should handle multiple arguments")
    void testRunWithMultipleArgs() throws Exception {
        dataLoader = new DataLoader();
        assertDoesNotThrow(() -> {
            dataLoader.run("arg1", "arg2", "arg3");
        });
    }
}
