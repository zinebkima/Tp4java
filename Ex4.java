import java.util.*;
import java.util.stream.Collectors;

public class Ex4 {
    public static void main(String[] args) {
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 17.5),
            new Etudiant("Bob", 9.0),
            new Etudiant("Charles", 13.0),
            new Etudiant("Diane", 15.5),
            new Etudiant("Eric", 11.0)
        );

        
        Map<String, List<Etudiant>> parMention = etudiants.stream()
            .collect(Collectors.groupingBy(e -> {
                if (e.getMoyenne() >= 16) return "Très Bien";
                if (e.getMoyenne() >= 14) return "Bien";
                if (e.getMoyenne() >= 12) return "Assez Bien";
                if (e.getMoyenne() >= 10) return "Passable";
                return "Insuffisant";
            }));

        System.out.println("Groupes par mention : " + parMention);

        DoubleSummaryStatistics stats = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .summaryStatistics();

        System.out.println("\n--- Statistiques de la classe ---");
        System.out.println("Nombre : " + stats.getCount());
        System.out.println("Max    : " + stats.getMax());
        System.out.println("Min    : " + stats.getMin());
        System.out.println("Moyenne: " + stats.getAverage());

        
        List<List<String>> matieresParEtudiant = Arrays.asList(
            Arrays.asList("Java", "SQL"),
            Arrays.asList("HTML", "CSS"),
            Arrays.asList("Java", "Spring")
        );

        List<String> toutesLesMatieres = matieresParEtudiant.stream()
            .flatMap(liste -> liste.stream()) 
            .distinct()                        
            .collect(Collectors.toList());

        System.out.println("\nToutes les matières uniques : " + toutesLesMatieres);
    }
}