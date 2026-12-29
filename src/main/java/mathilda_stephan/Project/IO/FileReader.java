package mathilda_stephan.Project.IO;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileReader implements InputReader {
    private String filePath;
    public FileReader(String filePath){
        this.filePath= filePath;
    }

    @Override
    public List<String> readLines() throws IOException {
        return Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
    }
}
