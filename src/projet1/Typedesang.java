package projet1;

public class Typedesang {
 private String groupe; // A, B, AB, O
 private String rhesus; // + ou 
public Typedesang(String groupe, String rhesus) {
 setGroupe(groupe);
 setRhesus(rhesus);
 }
 public String getGroupeSanguin() { return groupe + rhesus; }
 public String getGroupe() { return groupe; }
 public String getRhesus() { return rhesus; }
 public void setGroupe(String g) {
 if (!g.matches("A|B|AB|O"))
 throw new IllegalArgumentException("Groupe sanguin invalide: " +
 g);
 this.groupe = g;
 }
 public void setRhesus(String r) {
 if (!r.matches("[+-]"))
 throw new IllegalArgumentException("Rhésus invalide: " + r);
 this.rhesus = r;
 }
 public String getCompatibilite() {
 return switch (groupe + rhesus) {
 case "O-"-> "Donneur universel";
 case "AB+"-> "Receveur universel";
 default-> "Compatibilité spécifique";
 };
 }
 @Override
 public String toString() { return getGroupeSanguin(); }
 }