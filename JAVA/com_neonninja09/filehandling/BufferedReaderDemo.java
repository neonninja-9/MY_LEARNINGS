package filehandling;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class BufferedReaderDemo {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("buffered-reader-demo.txt");
        Files.write(path, Arrays.asList("line one", "line two"), StandardCharsets.UTF_8);

        BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);
        String line;

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        reader.close();
    }
}
