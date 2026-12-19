import java.util.Scanner;

class QuadraticEquationRoots{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        sc.close();
        double discriminant = b*b - 4*a*c;
        System.out.println("Discriminant: " + discriminant);
        if(discriminant > 0){
            System.out.println("Nature: Two Real Roots");
            System.out.println("Root 1: " + (-b + Math.sqrt(discriminant)) / (2*a));
            System.out.println("Root 2: " + (-b - Math.sqrt(discriminant)) / (2*a));
        }else if(discriminant == 0){
            System.out.println("Nature: One Real Root");
            System.out.println("Root 1: " + (-b / (2*a)));
        }else{
            System.out.println("Nature: Complex (No Real Roots)");
        }
    }
}