package mathilda_stephan.Project.IO;
import java.util.Scanner;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;

public class ConsoleReader implements InputReader{
    private Scanner sc= new Scanner(System.in);
    
    @Override
    public List<String> readLines() throws IOException {
    List<String> lines = new ArrayList<>();
    System.out.println("Enter lines (type 'done' when finished):");
    
    while (sc.hasNextLine()) {
        String line = sc.nextLine();
        if (line.equalsIgnoreCase("done")) break;
        lines.add(line);
    }
    return lines;
}
}
