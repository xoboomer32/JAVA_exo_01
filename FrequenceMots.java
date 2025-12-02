
public class FrequenceMots {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Entrez une phrase : ");
        String phrase = sc.nextLine();
        sc.close();

        String[] mots = phrase.toLowerCase().split("\\s+"); // découpe simple par espaces
        java.util.HashMap<String, Integer> freq = new java.util.HashMap<String, Integer>();

        for (int i = 0; i < mots.length; i++) {
            String mot = mots[i].trim();
            if (mot.equals("")) continue;
            if (freq.containsKey(mot)) {
                freq.put(mot, freq.get(mot) + 1);
            } else {
                freq.put(mot, 1);
            }
        }

        System.out.println("Fréquence des mots :");
        for (String k : freq.keySet()) {
            System.out.println(k + " -> " + freq.get(k));
        }
    }
}
