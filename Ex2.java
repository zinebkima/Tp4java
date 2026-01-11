
	import java.util.*;
	import java.util.function.*;

	public class Ex2 {
	    public static void main(String[] args) {
	        
	       
	        List<Integer> nombres = Arrays.asList(5, 12, 8, 20, 3, 15);
	        Predicate<Integer> estPairEtGrand = n -> (n % 2 == 0) && (n > 10);
	        
	        System.out.print("Nombres pairs > 10 : ");
	        nombres.forEach(n -> {
	            if (estPairEtGrand.test(n)) System.out.print(n + " ");
	        });
	        System.out.println("\n");

	        
	        List<String> mots = Arrays.asList("Java", "Lambda", "Interface");
	        Function<String, Integer> calculerLongueur = s -> s.length();
	        
	        System.out.println("Longueurs des mots :");
	        mots.forEach(m -> System.out.println(m + " -> " + calculerLongueur.apply(m)));
	        System.out.println();

	 
	        List<Produit> produits = Arrays.asList(
	            new Produit("Ordinateur", 1200),
	            new Produit("Souris", 25),
	            new Produit("Clavier", 80)
	        );

	       
	        produits.sort(Comparator.comparingDouble(p -> p.prix));

	        System.out.println("Produits triés par prix croissant :");
	        produits.forEach(System.out::println);
	    }
	}

	
	class Produit {
	    String nom;
	    double prix;

	    Produit(String nom, double prix) { this.nom = nom; this.prix = prix; }
	    @Override
	    public String toString() { return nom + " (" + prix + "€)"; }
	}


