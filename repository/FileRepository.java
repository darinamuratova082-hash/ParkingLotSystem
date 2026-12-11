package repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileRepository {

    private final Path filePath = Path.of("parking_data.txt");

    public void save(String data) {

        try {
            Files.writeString(
                    filePath,
                    data,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public void load() {

        try {
            if (Files.exists(filePath)) {
                String data = Files.readString(filePath);
                System.out.println(data);
            } else {
                System.out.println("No saved data found.");
            }

        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
