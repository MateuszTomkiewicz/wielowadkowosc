public class Main {

    public static void main(String[] args) {

        GlownyView view = new GlownyView();
        UzytkownikModel model = new UzytkownikModel();
        new GlownyController(model, view);

        view.setVisible(true);
    }

}