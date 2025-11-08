import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler
{
    public static  boolean checkFileExist(Path path)
    {
        if(Files.exists(path))
            return true;
        return false;
    }

    public static String readFile(Path path)
    {
        try
        {
            var fileDataLines = Files.readAllLines(path);
            var fileData = String.join("\n", fileDataLines);
            return fileData;
        } catch (IOException e) {
            throw new MyIOException(e.getMessage());
        }
    }

    public static void writeFile(Path path, String newFileData)
    {
        try{
            Files.write(path, newFileData.getBytes(StandardCharsets.UTF_8));
        }
        catch (IOException e) {
            throw new MyIOException(e.getMessage());
        }
    }
}
