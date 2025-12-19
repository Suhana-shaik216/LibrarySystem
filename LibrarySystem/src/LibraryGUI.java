import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LibraryGUI extends JFrame implements ActionListener {

    // Backend
    Library library = new Library();

    // UI Components
    JTextField txtId, txtTitle, txtAuthor, txtPrice;
    JTextArea displayArea;

    JButton btnAdd, btnRent, btnReturn, btnAvailable, btnRented;

    public LibraryGUI() {

        setTitle("Library Book Rental System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel (form)
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Book ID:"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Title:"));
        txtTitle = new JTextField();
        panel.add(txtTitle);

        panel.add(new JLabel("Author:"));
        txtAuthor = new JTextField();
        panel.add(txtAuthor);

        panel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        panel.add(txtPrice);

        add(panel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));

        btnAdd = new JButton("Add Book");
        btnRent = new JButton("Rent Book");
        btnReturn = new JButton("Return Book");
        btnAvailable = new JButton("Available");
        btnRented = new JButton("Rented");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRent);
        buttonPanel.add(btnReturn);
        buttonPanel.add(btnAvailable);
        buttonPanel.add(btnRented);

        add(buttonPanel, BorderLayout.CENTER);

        // Display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(displayArea);
        add(scroll, BorderLayout.SOUTH);

        // Add button actions
        btnAdd.addActionListener(this);
        btnRent.addActionListener(this);
        btnReturn.addActionListener(this);
        btnAvailable.addActionListener(this);
        btnRented.addActionListener(this);

        // Add some default books
        library.addBook(new Book(101, "Java Programming", "James Gosling", 450));
        library.addBook(new Book(102, "Data Structures", "Mark Allen", 350));
        library.addBook(new Book(103, "Algorithms", "Thomas Cormen", 500));
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {
            try {
                int id = Integer.parseInt(txtId.getText());
                String title = txtTitle.getText();
                String author = txtAuthor.getText();
                double price = Double.parseDouble(txtPrice.getText());

                Book book = new Book(id, title, author, price);
                library.addBook(book);

                displayArea.setText("✅ Book added successfully!");

            } catch (Exception ex) {
                displayArea.setText("❌ Invalid input!");
            }
        }

        if (e.getSource() == btnRent) {
            try {
                int id = Integer.parseInt(txtId.getText());
                boolean result = library.rentBook(id);

                if (result)
                    displayArea.setText("✅ Book rented successfully!");
                else
                    displayArea.setText("❌ Book not available!");

            } catch (Exception ex) {
                displayArea.setText("❌ Enter valid Book ID");
            }
        }

        if (e.getSource() == btnReturn) {
            try {
                int id = Integer.parseInt(txtId.getText());
                boolean result = library.returnBook(id);

                if (result)
                    displayArea.setText("✅ Book returned successfully!");
                else
                    displayArea.setText("❌ Book not rented / not found!");

            } catch (Exception ex) {
                displayArea.setText("❌ Enter valid Book ID");
            }
        }

        if (e.getSource() == btnAvailable) {
            displayArea.setText("--- Available Books ---\n");

            for (int i = 0; i < 1000; i++) {
                Book b = library.recursiveSearch(i, 0);
                if (b != null && b.isAvailable()) {
                    displayArea.append(b.toString() + "\n");
                }
            }
        }

        if (e.getSource() == btnRented) {
            displayArea.setText("--- Rented Books ---\n");

            for (int i = 0; i < 1000; i++) {
                Book b = library.recursiveSearch(i, 0);
                if (b != null && !b.isAvailable()) {
                    displayArea.append(b.toString() + "\n");
                }
            }
        }
    }

    public static void main(String[] args) {
        new LibraryGUI().setVisible(true);
    }
}