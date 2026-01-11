
import java.util.*;
import java.util.stream.Collectors;

class Etudiant {
    private String nom;
    private double moyenne;

    Etudiant(String nom, double moyenne) {
        this.nom = nom;
        this.moyenne = moyenne;
    }

    public String getNom() { return nom; }
    public double getMoyenne() { return moyenne; }

    @Override
    public String toString() { return nom + " (" + moyenne + ")"; }
}

public class Ex3 {
    public static void main(String[] args) {
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 14.5),
            new Etudiant("Bob", 9.0),
            new Etudiant("Charles", 16.0),
            new Etudiant("Diane", 11.5),
            new Etudiant("Eric", 8.5)
        );

        
        List<String> resultats = etudiants.stream()
            .filter(e -> e.getMoyenne() > 10)                        
            .sorted(Comparator.comparing(Etudiant::getMoyenne).reversed()) 
            .map(e -> e.getNom().toUpperCase())                     
            .collect(Collectors.toList());                          

        System.out.println("Noms des admis (par ordre de mérite) : " + resultats);

      
        double moyenneGenerale = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .average()                                              
            .orElse(0.0);                                           

        System.out.println("Moyenne générale de la classe : " + moyenneGenerale);
    }
}