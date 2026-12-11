import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;

public class FileScan {
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Usage: java FileScan [filename]");
            return;
        }

        Path selected = args.length == 1 ? Path.of(args[0]) : chooseFile();
        if (selected == null) {
            System.out.println("No file selected.");
            return;
        }

        try {
            printFileReport(selected);
        } catch (IOException exception) {
            System.err.println("Could not read " + selected + ": " + exception.getMessage());
        }
    }

    private static Path chooseFile() {
        Path source = Files.isDirectory(Path.of("src")) ? Path.of("src") : Path.of(".");
        JFileChooser chooser = new JFileChooser(source.toFile());
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath();
        }
        return null;
    }

    private static void printFileReport(Path file) throws IOException {
        long lines = 0;
        long words = 0;
        long characters = 0;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lines++;
                String stripped = line.strip();
                if (!stripped.isEmpty()) {
                    words += stripped.split("\\s+").length;
                }
                characters += line.length();
            }
        }

        System.out.println("File: " + file.getFileName());
        System.out.println("Lines: " + lines);
        System.out.println("Words: " + words);
        System.out.println("Characters: " + characters);
    }
}
