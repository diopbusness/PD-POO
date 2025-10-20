
public class TestListePoupee {
    public static void main(String[] args) {
        PoupeeRusse p1 = new PoupeeRusse(3);
        PoupeeRusse p2 = new PoupeeRusse(5);
        PoupeeRusse p3 = new PoupeeRusse(7);

        ListePoupee liste = new ListePoupee();

        liste.add(p1);
        liste.add(p2);
        liste.add(p3);

        System.out.println(liste);
    }
}