package projet1;

import java.util.Scanner;

public class Main {
   // private static void lancerUI() { AppSangUI.main(new String[]{}); }
    private static void lancerConsole() { MainConsole.main11(new String[]{}); }

    public static void main(String[] args) {
        // 1) Arguments de lancement
        if (args != null && args.length > 0) {
            String a0 = args[0].toLowerCase();
            switch (a0) {
                //case "--ui":
              //  case "--swing":
                   // lancerUI();
                   // return;
                case "--console":
                case "--cli":
                    lancerConsole();
                    return;
                default:
                    System.out.println("Argument inconnu: " + args[0] + " (utilisez --ui ou --console)");
            }
        }

        // 2) Choix interactif si aucun argument
        try {
            System.out.println("=== Choisissez le mode ===");
            System.out.println("1. Interface graphique (Swing)");
            System.out.println("2. Console (CLI)");
            System.out.print("Votre choix: ");
            Scanner sc = new Scanner(System.in);
            int choix = sc.nextInt();
            sc.nextLine();
            if (choix == 1)
            	lancerConsole(); 
          //  else lancerUI();
        } catch (Exception e) {
            // 3) Fallback : tente UI puis console
           // try { lancerUI(); } catch (Exception ex) { lancerConsole(); } 
        	System.out.println(e.getMessage());
        }
    }
}

