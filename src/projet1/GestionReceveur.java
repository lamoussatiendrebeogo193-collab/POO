package projet1;

import java.util.*;
public class GestionReceveur {
private List<Receveur> receveurs = new ArrayList<>();
public List<Receveur> getReceveurs() { return receveurs; }
public void ajouterReceveur(Receveur r) { receveurs.add(r); }
public void supprimerReceveur(String nom) { receveurs.removeIf(r->
r.getNom().equalsIgnoreCase(nom)); }
public Receveur chercherParNom(String nom) {
return receveurs.stream().filter(r->
r.getNom().equalsIgnoreCase(nom)).findFirst().orElse(null);
}
}