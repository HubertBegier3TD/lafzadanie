
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class Zad extends JFrame {

    private static final String CONFIG_FILE = "config.properties";
    private static final String THEME_KEY = "theme";

    public Zad() {

        setTitle("omg ustawienia");
        setSize(1920,1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createUI();
    }

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();
        JMenu viewMenu = new JMenu("Widok");

        JMenuItem lightMode = new JMenuItem("jasno");
        JMenuItem darkMode = new JMenuItem("ciemno");

        lightMode.addActionListener(e -> changeTheme("light"));
        darkMode.addActionListener(e -> changeTheme("dark"));

        viewMenu.add(lightMode);
        viewMenu.add(darkMode);

        menuBar.add(viewMenu);
        setJMenuBar(menuBar);
    }

    private void createUI() {

        JPanel panel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();

        JTextField textField = new JTextField(15);
        JButton button = new JButton("ta");
        JCheckBox checkBox = new JCheckBox("tak, chce sprzedac nerke (akceptuje)");

        topPanel.add(textField);
        topPanel.add(button);
        topPanel.add(checkBox);

        String[] columns = {"ID","Imię","Wiek"};

        Object[][] data = {
                {1,"cos",56},
                {2,"drugie",3540983},
                {3,"trzy",1923}
        };

        JTable table = new JTable(new DefaultTableModel(data,columns));

        panel.add(topPanel,BorderLayout.NORTH);
        panel.add(new JScrollPane(table),BorderLayout.CENTER);

        add(panel);
    }

    private void changeTheme(String theme) {
        try {
            if(theme.equals("dark"))
                FlatDarkLaf.setup();
            else
                FlatLightLaf.setup();
            SwingUtilities.updateComponentTreeUI(this);

            saveTheme(theme);

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
    private static void saveTheme(String theme) {
        try {
            Properties props = new Properties();
            props.setProperty(THEME_KEY, theme);

            FileOutputStream out = new FileOutputStream(CONFIG_FILE);
            props.store(out, "ustawienia");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    private static String loadTheme() {

        try {
            Properties props = new Properties();
            FileInputStream in = new FileInputStream(CONFIG_FILE);
            props.load(in);

            return props.getProperty(THEME_KEY,"light");

        } catch(Exception e) {
            return "light";
        }
    }
    public static void main(String[] args) {

        try {

            String theme = loadTheme();

            if(theme.equals("dark"))
                FlatDarkLaf.setup();
            else
                FlatLightLaf.setup();

        } catch(Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new Zad().setVisible(true);
        });
    }
}