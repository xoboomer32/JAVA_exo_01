
public class PlusGrand {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Entrez le premier entier : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième entier : ");
        int b = sc.nextInt();
        sc.close();

        if (a > b) {
            System.out.println(a + " est le plus grand.");
        } else if (b > a) {
            System.out.println(b + " est le plus grand.");
        } else {
            System.out.println("Les deux entiers sont égaux : " + a);
        }
    }
}
