import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Main extends JFrame {
    private JTextArea textDisplay;
    private JTextField textYears;
    private ProductSales prodsale;

    public Main(){
        prodsale = new ProductSales();

        setTitle("Product Sales Application");
        setSize(450,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        textDisplay = new JTextArea();
        textDisplay.setEditable(false);
        add(new JScrollPane(textDisplay), BorderLayout.CENTER);

        textYears = new JTextField();
        textYears.setEditable(false);
        JPanel bottom = new JPanel();
        bottom.add(new JLabel("Years processed: "));
        bottom.add(textYears);
        add(bottom, BorderLayout.SOUTH);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");

        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem saveItem = new JMenuItem("Save Product");
        JMenuItem loadItem = new JMenuItem("Load Product");
        JMenuItem clearItem = new JMenuItem("Clear");

        fileMenu.add(exitItem);
        fileMenu.add(loadItem);
        fileMenu.add(saveItem);
        fileMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        exitItem.addActionListener(e -> System.exit(0));
        loadItem.addActionListener(e -> loadData());
        saveItem.addActionListener(e -> saveData());
        clearItem.addActionListener(e -> clearData());

    }

    private void loadData(){
        int total = prodsale.GetTotalSales();
        double average = prodsale.GetAverageSales();
        int overlimit = prodsale.GetSalesOverLimit();
        int underlimit = prodsale.GetSalesUnderLimit();
        int years = prodsale.GetProductProcessed();

        String output = "DATA LOG\n"
                        + "**********************************\n"
                        + "Total Sales: " + total + "\n"
                        + "Average Sales: " + average + "\n"
                        + "Sales over limit: " + overlimit + "\n"
                        + "Sales under limit: " + underlimit + "\n"
                        + "**********************************";

        textDisplay.setText(output);
        textYears.setText(String.valueOf(years));
    }

    private void saveData() {
        try (PrintWriter writer = new PrintWriter("data.txt")) {
            writer.print(textDisplay.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving data");
        }

    }

    private void clearData(){
        textDisplay.setText("");
        textYears.setText("");
    }

    public static void main(String[] args) {
SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}