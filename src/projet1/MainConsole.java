package projet1;

import java.util.*;

public class MainConsole {
    public static void main11(String[] args) {
        GestionDonneur gd = new GestionDonneur();
        GestionReceveur gr = new GestionReceveur();
        GestionDon gdon = new GestionDon();
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n--- MENU CONSOLE ---");
            System.out.println("1. Ajouter donneur");
            System.out.println("2. Lister donneurs");
            System.out.println("3. Ajouter receveur");
            System.out.println("4. Ajouter don");
            System.out.println("5. Afficher dons");
            System.out.println("0. Quitter");
            System.out.print("Votre choix: ");
            choix = sc.nextInt(); sc.nextLine();

            try {
                switch (choix) {
                    case 1 -> {
                        System.out.print("Nom: "); String nom = sc.nextLine();
                        System.out.print("Email: "); String email = sc.nextLine();
                        System.out.print("Téléphone: "); String tel = sc.nextLine();
                        System.out.print("Groupe (A,B,AB,O): "); String g = sc.nextLine();
                        System.out.print("Rhésus (+/-): "); String r = sc.nextLine();
                        gd.ajouterDonneur(new Donneur(nom, email, tel, new Typedesang(g, r)));
                    }
                    case 2 -> gd.afficherTousLesDonneurs();
                    case 3 -> {
                        System.out.print("Nom: "); String nom = sc.nextLine();
                        System.out.print("Email: "); String email = sc.nextLine();
                        System.out.print("Téléphone: "); String tel = sc.nextLine();
                        System.out.print("Groupe (A,B,AB,O): "); String g = sc.nextLine();
                        System.out.print("Rhésus (+/-): "); String r = sc.nextLine();
                        gr.ajouterReceveur(new Receveur(nom, email, tel, new Typedesang(g, r)));
                    }
                    case 4 -> {
                        if (gd.getDonneurs().isEmpty() || gr.getReceveurs().isEmpty()) {
                            System.out.println("❌ Ajoutez donneur et receveur avant de créer un don.");
                        } else {
                            Donneur d = gd.getDonneurs().get(0);
                            Receveur r = gr.getReceveurs().get(0);
                           // gdon.ajouterDon(new Don(d, r, java.time.LocalDate.now(), 450));
                        }
                    }
                    case 5 -> gdon.afficherDons();
                    case 0 -> System.out.println("Fin du programme.");
                }
            } catch (Exception e) {
                System.out.println("Erreur: " + e.getMessage());
            }
        } while (choix != 0);
        sc.close();
    }

	
}


