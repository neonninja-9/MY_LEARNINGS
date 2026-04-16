package filehandling;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class FileWriteReadDemo {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("interview-notes.txt");
        List<String> lines = Arrays.asList("Java", "OOP", "Collections", "Threads");

        Files.write(path, lines, StandardCharsets.UTF_8);

        List<String> savedLines = Files.readAllLines(path, StandardCharsets.UTF_8);
        System.out.println(savedLines);
    }
}
