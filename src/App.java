import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
            String[] rotfrukter = {"morot", "potatis", "rodbetor", "kalrot"};
        Scanner tangentbord = new Scanner(System.in);
        int poäng = 0;

        System.out.println("Gissa en rotfrukt! Du har 3 försök.");
        for (int i = 0; i < 3; i++) {
            System.out.print("Gissning " + (i + 1) + ": ");
            String gissning = tangentbord.nextLine();

            boolean rätt = false;
            for (String rotfrukt : rotfrukter) {
                if (gissning.equals(rotfrukt)) {
                    rätt = true;
                    break;
                }
            }
            if (rätt) {
                System.out.println("Rätt!");
                poäng++;
            } else {
                System.out.println("Fel!");
            }
        }

        System.out.println("Du fick " + poäng + " poäng av 3 möjliga.");
        tangentbord.close();
    }
}
