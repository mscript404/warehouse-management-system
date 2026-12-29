package mathilda_stephan.Project.IO;
import java.io.IOException;
import java.util.List;

public interface OutputWriter {
    void writeLines(List<String> lines) throws IOException;
}
