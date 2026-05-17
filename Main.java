import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

        String filePath = "words.txt";

        String regex = "^[+-][5-9]+[5-9A-G]*-$";

        Pattern pattern = Pattern.compile(regex);

        System.out.println("--- Пошук слів за регулярним виразом: " + regex + " ---\n");
        System.out.println("Знайдені слова, що відповідають умові:");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 1;
            boolean found = false;

            while ((line = br.readLine()) != null)
            {
                String word = line.trim();

                if (!word.isEmpty()) {
                    Matcher matcher = pattern.matcher(word);

                    if (matcher.matches()) {
                        System.out.println("Рядок " + lineNumber + ": " + word);
                        found = true;
                    }
                }
                lineNumber++;
            }

            if (!found) {
                System.out.println("Збігів не знайдено.");
            }

        } catch (IOException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
            System.err.println("Переконайтеся, що файл '" + filePath + "' створено в кореневій папці проекту.");
        }
    }
}
