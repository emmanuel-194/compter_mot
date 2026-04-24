import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class compter_mot {
    public static void main(String[] args) {

        File file = new File("texte.txt");
        int totalWords = 0;

        try {

            Scanner fileScanner = new Scanner(file);


            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                String[] words = line.trim().split("\\s+");

                if (!line.trim().isEmpty()) {
                    totalWords += words.length;
                }
            }

            System.out.println("Le fichier contient un total de : " + totalWords + " mots.");

            // Fermeture du scanner
            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Erreur : Le fichier 'texte.txt' est introuvable.");
            System.out.println("Assurez-vous de l'avoir créé à la racine du projet.");
        }
    }
}