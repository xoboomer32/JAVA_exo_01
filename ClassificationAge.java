
public class ClassificationAge {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Quel est votre âge ? ");
        int age = sc.nextInt();
        sc.close();

        if (age < 0) {
            System.out.println("Âge invalide.");
        } else if (age < 12) {
            System.out.println("Enfant");
        } else if (age <= 17) {
            System.out.println("Adolescent");
        } else {
            System.out.println("Adulte");
        }
    }
}
