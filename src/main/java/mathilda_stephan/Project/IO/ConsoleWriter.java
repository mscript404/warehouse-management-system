package mathilda_stephan.Project.IO;
import java.io.IOException;
import java.util.List;

public class ConsoleWriter implements OutputWriter {
    
    @Override
    public void writeLines(List<String> lines) throws IOException{
        for(String line : lines){
            System.out.println(line);
        }
    }
}
