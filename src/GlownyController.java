import javax.swing.*;
import java.util.concurrent.ExecutionException;

public class GlownyController {

    private UzytkownikModel model;
    private GlownyView view;

    public GlownyController(UzytkownikModel model, GlownyView view) {

        this.model = model;
        this.view = view;

        view.loginButton.addActionListener(e -> logowanie());

    }

    private void logowanie() {

        String user = view.loginField.getText();
        String pass = new String(view.passwordField.getPassword());

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() throws Exception {

                view.loginButton.setEnabled(false);
                view.statusLabel.setText("Trwa weryfikacja danych...");

                return model.walidujLogowanie(user, pass);

            }

            @Override
            protected void done() {

                try {

                    boolean wynik = get();

                    if(wynik) {
                        view.statusLabel.setText("Logowanie pomyślne!");
                    } else {
                        view.statusLabel.setText("Błędny login lub hasło!");
                    }

                } catch (InterruptedException | ExecutionException e) {
                    view.statusLabel.setText("Błąd logowania");
                }

                view.loginButton.setEnabled(true);

            }

        }.execute();

    }
}