package mathilda_stephan.Project.IO;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.nio.charset.StandardCharsets;

public class FileWriter implements OutputWriter{
    private String filePath;
    public FileWriter(String path){
        filePath=path;
    }
    
    public void writeLines(List<String> lines) throws IOException{
        Files.write(Paths.get(filePath),lines, StandardCharsets.UTF_8);
    }
}
