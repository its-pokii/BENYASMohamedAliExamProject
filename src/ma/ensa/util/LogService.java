
package ma.ensa.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {

    private static final String FILE_NAME = "logs.txt";

    public static synchronized void enregistrer(
            String utilisateur,
            String operation,
            String resultat) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String date = LocalDateTime.now().format(formatter);

        String log = date
                + " | Utilisateur: " + utilisateur
                + " | Operation: " + operation
                + " | Resultat: " + resultat
                + System.lineSeparator();

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {

            writer.write(log);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
