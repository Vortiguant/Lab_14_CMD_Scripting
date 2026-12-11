import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> rows = new ArrayList<>();
        do {
            String first = SafeInput.getNonZeroLenString(input, "First name");
            String last = SafeInput.getNonZeroLenString(input, "Last name");
            String id = SafeInput.getRegExString(input, "ID number (six digits)", "\\d{6}");
            String email = SafeInput.getRegExString(input, "Email", "[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
            int birthYear = SafeInput.getRangedInt(input, "Birth year", 1000, 9999);
            rows.add(csvField(first) + "," + csvField(last) + "," + id + "," + csvField(email) + "," + birthYear);
        } while (SafeInput.getYNConfirm(input, "Add another record?"));

        String filename = SafeInput.getRegExString(input, "File name without extension", "[A-Za-z0-9_-]+");
        Path file = Path.of("src", filename + ".csv");
        try {
            Files.write(file, rows, StandardOpenOption.CREATE_NEW);
            System.out.println("Saved " + rows.size() + " records to " + file);
        } catch (IOException exception) {
            System.err.println("Could not save " + file + ": " + exception.getMessage());
        }
    }

    private static String csvField(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
