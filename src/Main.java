import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        System.out.print("Введите путь к рабочему файлу: ");
        Scanner scanner = new Scanner(System.in);
        String stringPath = scanner.nextLine();
        try
        {
            Path path = Paths.get(stringPath);
            if(!FileHandler.checkFileExist(path))
                throw new MyIOException("Файл не существует");
            var fileData = FileHandler.readFile(path);
            System.out.println("В файле содержатся следующие данные:\n" + fileData + "\nХотите записать в файл новые данные? (Y/N (def - Y)): ");
            var userAnswer = scanner.nextLine();
            if(!userAnswer.toLowerCase().equals("n"))
            {
                System.out.println("Введите новый текст: ");
                var newFileData = scanner.nextLine();
                FileHandler.writeFile(path, newFileData);
            }
        } catch (MyIOException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


}