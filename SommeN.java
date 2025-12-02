
public class SommeN {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Entrez N (>=0) : ");
        int N = sc.nextInt();
        sc.close();

        if (N < 0) {
            System.out.println("N doit être >= 0.");
            return;
        }

        int somme = 0;
        for (int i = 1; i <= N; i++) {
            somme = somme + i;
        }
        System.out.println("La somme des " + N + " premiers entiers est : " + somme);
    }
}
