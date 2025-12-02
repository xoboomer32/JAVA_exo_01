
public class SansDoublons {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        java.util.HashSet<String> mots = new java.util.HashSet<String>();

        System.out.println("Entrez des mots (tapez stop pour terminer) :");
        while (true) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("stop")) break;
            if (!line.equals("")) mots.add(line);
        }
        sc.close();

        System.out.println("Mots sans doublons :");
        for (String m : mots) {
            System.out.println("- " + m);
        }
    }
}
