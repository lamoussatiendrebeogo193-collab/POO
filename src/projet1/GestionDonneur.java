package projet1;

import java.util.*;
 public class GestionDonneur {
 private List<Donneur> donneurs = new ArrayList<>();
 public List<Donneur> getDonneurs() { return donneurs; }
 public void ajouterDonneur(Donneur d) { donneurs.add(d); }
 public void supprimerDonneur(String nom) { donneurs.removeIf(d->
 d.getNom().equalsIgnoreCase(nom)); }
 public Donneur chercherParNom(String nom) {
 return donneurs.stream().filter(d->
 d.getNom().equalsIgnoreCase(nom)).findFirst().orElse(null);
 }
 public List<Donneur> chercherParGroupeSanguin(String gs) {
 return donneurs.stream().filter(d->
 d.getTypeSanguin().getGroupeSanguin().equalsIgnoreCase(gs)).toList();
 }
 public void afficherTousLesDonneurs() {
 donneurs.forEach(System.out::println); }
 }