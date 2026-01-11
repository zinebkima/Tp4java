import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Ex5 {
    public static void main(String[] args) {
        String cheminFichier = "texte.txt"; 

        try (Stream<String> lignes = Files.lines(Paths.get(cheminFichier))) {
            
           
            List<String> mots = lignes
                .flatMap(ligne -> Arrays.stream(ligne.split("\\s+"))) 
                .map(mot -> mot.replaceAll("[^a-zA-Z]", ""))     
                .filter(mot -> !mot.isEmpty())                   
                .toList();

            
            long nbMots = mots.size();
            System.out.println("Nombre total de mots : " + nbMots);

            
            String motPlusLong = mots.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("Aucun mot trouvé");
            System.out.println("Le mot le plus long : " + motPlusLong);

            
            String voyelles = "aeiouyAEIOUY";
            List<String> motsVoyelles = mots.stream()
                .filter(mot -> voyelles.indexOf(mot.charAt(0)) != -1)
                .distinct() 
                .toList();
            
            System.out.println("Mots commençant par une voyelle : " + motsVoyelles);

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
    }
}