import javax.swing.SwingUtilities;
import windows.MainNavigator;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MainNavigator navigator = new MainNavigator();
                navigator.showLogin();
            }
        });
    }
}
