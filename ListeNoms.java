
public class ListeNoms {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        java.util.ArrayList<String> noms = new java.util.ArrayList<String>();

        System.out.println("Entrez des noms (tapez stop pour terminer) :");
        while (true) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("stop")) break;
            if (!line.equals("")) noms.add(line);
        }
        sc.close();

        System.out.println("Noms enregistrés :");
        for (int i = 0; i < noms.size(); i++) {
            System.out.println((i + 1) + ". " + noms.get(i));
        }
    }
}
