package projet1;
import java.util.*;

public class GestionDon {
private List<Don> dons = new ArrayList<>();
public List<Don> getDons() { return dons; }
public void ajouterDon(Don d) { dons.add(d); }
public void afficherDons() { dons.forEach(System.out::println);}
}

