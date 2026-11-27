import java.util.ArrayList;
import java.util.List;

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();

    public Vrchol pridejVrchol(String nazev) {
        Vrchol vrchol = new Vrchol(nazev);
        vrcholy.add(vrchol);
        return vrchol;
    }

    public void pridejHranu(Vrchol u, Vrchol v) {
        vrcholy.contains(u);
        vrcholy.contains(v);

        Hrana hrana = new Hrana(u, v);
        hrany.add(hrana);
    }

    public void vypisVrcholy(){
        System.out.println(vrcholy);
    }

    public void vypisHrany(){
        System.out.println(hrany);
    }

    public void vypisSousedy(String vrchol){

        for (Hrana hrana : hrany) {
            if (hrana.getU().getNazev().equals(vrchol)) {
                System.out.println(hrana.getV().getNazev());
            }

            else if (hrana.getV().getNazev().equals(vrchol)) {
                System.out.println(hrana.getU().getNazev());
            }
        }
    }
}
