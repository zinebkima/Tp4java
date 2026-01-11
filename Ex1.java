
public class Ex1 {

@FunctionalInterface
interface Operation {
    double calculer(double a, double b);
}

public class TestLambda {
    public static void main(String[] args) {
        
        Operation addition = (x, y) -> x + y;
       
        Operation soustraction = (x, y) -> x - y;
        
        Operation multiplication = (x, y) -> x * y;
        
       
        Operation division = (x, y) -> {
            if (y == 0) {
                System.out.println("Erreur : Division par zéro impossible !");
                return Double.NaN;
            }
            return x / y;
        };

       
        System.out.println("Résultats des tests ");
        System.out.println("Addition (10 + 5)       : " + addition.calculer(10, 5));
        System.out.println("Soustraction (10 - 5)   : " + soustraction.calculer(10, 5));
        System.out.println("Multiplication (10 * 5) : " + multiplication.calculer(10, 5));
        System.out.println("Division (10 / 5)       : " + division.calculer(10, 5));
        System.out.println("Division par zéro (10/0): " + division.calculer(10, 0));
    }
}
}