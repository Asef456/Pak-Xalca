package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {

    public static String readFromJson(String fileName) {

        String jsonBody = null;
        try {
            jsonBody = new String(Files.readAllBytes(Paths.get("src/test/resources/payloads/" + fileName)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return jsonBody;
    }
}
