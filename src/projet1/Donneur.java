 package projet1;
 
 import java.util.regex.Pattern;
      public class Donneur {
		 private String nom;
		 private String email;
		 private String telephone;
		 private Typedesang typeSanguin;
		 public Donneur(String nom, String email, String telephone, Typedesang
		 typeSanguin) {
		 setNom(nom);
		 setEmail(email);
		 setTelephone(telephone);
		 this.typeSanguin = typeSanguin;
		 }
		 public String getNom() { return nom; }
		 public void setNom(String nom) {
		 if (nom == null || nom.trim().isEmpty())
		 throw new IllegalArgumentException("Le nom ne peut pas être vide");
		 this.nom = nom;
		 }
		 public String getEmail() { return email; }
		 public void setEmail(String email) {
		 if (!Pattern.matches("^[\\w.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
		 email))
		 throw new IllegalArgumentException("Email invalide: " + email);
		 this.email = email;
		 }
		 public String getTelephone() { return telephone; }
		 public void setTelephone(String tel) {
		 if (!tel.matches("^\\+?[0-9]{8,15}$"))
		 throw new
		 IllegalArgumentException("Numéro de téléphone invalide: " + tel);
		 this.telephone = tel;
		 }
		 public Typedesang getTypeSanguin() { return typeSanguin; }
		 @Override
		 public String toString() {
		 return nom + " | " + email + " | " + telephone + " | " + typeSanguin;
		}
		 
		 }