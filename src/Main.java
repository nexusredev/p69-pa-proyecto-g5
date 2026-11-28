import javax.swing.SwingUtilities;
import view.EstilosUI;
import view.FrmLogin;

public class Main {
    public static void main(String[] args) {
        EstilosUI.inicializarTema();
        SwingUtilities.invokeLater(() -> {
            new FrmLogin().setVisible(true);
        });
    }
}