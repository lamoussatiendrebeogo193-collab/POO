package projet1;

import javax.swing.*;
import java.awt.*;

public class AppSangUI extends JFrame {
    public AppSangUI() {
        setTitle("Gestion Don de Sang");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane onglets = new JTabbedPane();
        onglets.add("Donneurs", new JLabel("Formulaire donneur ici"));
        onglets.add("Receveurs", new JLabel("Formulaire receveur ici"));
        onglets.add("Dons", new JLabel("Formulaire don ici"));

        add(onglets, BorderLayout.CENTER);
    }

    public static void main1(String[] args) {
        SwingUtilities.invokeLater(() -> new AppSangUI().setVisible(true));
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}
}


