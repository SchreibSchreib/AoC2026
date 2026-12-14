package com.aoc26.io.raw;

import com.aoc26.io.raw.api.InputSource;

public class RessourceInput implements InputSource {

    private final String _resourcePath;
    private final ClassLoader _classLoader;

    public RessourceInput(String resourcePath) {
        _resourcePath = resourcePath;
        _classLoader = RessourceInput.class.getClassLoader();
        }

    @Override
    public String readInput() {
        try (var inputStream = _classLoader.getResourceAsStream(_resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + _resourcePath);
            }
            return new String(inputStream.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read resource: " + _resourcePath, e);
        }
    }
}
