package battlearena;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class HistoryService {
    private static final Path FILE_PATH = Paths.get("match_history.txt");

    public static synchronized void saveRecord(MatchRecord record) throws IOException {
        if (!Files.exists(FILE_PATH)) {
            Files.createFile(FILE_PATH);
        }
        String line = record.toString() + System.lineSeparator();
        Files.write(FILE_PATH, line.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<MatchRecord> loadRecords() throws IOException {
        List<MatchRecord> records = new ArrayList<>();
        if (!Files.exists(FILE_PATH)) {
            return records;
        }

        List<String> lines = Files.readAllLines(FILE_PATH);
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                MatchRecord record = MatchRecord.fromString(line);
                if (record != null) {
                    records.add(record);
                }
            }
        }
        return records;
    }
}