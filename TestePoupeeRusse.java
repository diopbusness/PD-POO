public class TestePoupeeRusse {
    public static void main(String[] args) {
        PoupeeRusse p1 = new PoupeeRusse(10);
        PoupeeRusse p2 = new PoupeeRusse(5);

        p1.ouvrir();
        p2.fermer();
        p2.placerDans(p1);
        p1.fermer();

        System.out.println(p1);
        System.out.println(p2);
    }
}

