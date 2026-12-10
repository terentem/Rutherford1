package com.fuib.rutherford.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {

    private static final String BASE_PATH = "src/test/resources/json/repository/%s.json";

    public String fromFile(String fileName) throws IOException {
        return Files.readString(
                Paths.get(String.format(BASE_PATH, fileName))
        );
    }
}
