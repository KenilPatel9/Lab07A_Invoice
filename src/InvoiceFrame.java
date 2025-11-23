import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvoiceFrame extends JFrame {

    private JTextField txtName, txtStreet, txtCity, txtState, txtZip;
    private JTextField txtProduct, txtPrice, txtQuantity;
    private JTextArea txtOutput;
    private Invoice invoice;

    public InvoiceFrame() {
        setTitle("Invoice Entry Form");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // -----------------------------
        // TOP PANEL - CUSTOMER DATA
        // -----------------------------
        JPanel customerPanel = new JPanel(new GridLayout(6, 2));
        customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Address"));

        txtName = new JTextField();
        txtStreet = new JTextField();
        txtCity = new JTextField();
        txtState = new JTextField();
        txtZip = new JTextField();

        customerPanel.add(new JLabel("Name:"));
        customerPanel.add(txtName);
        customerPanel.add(new JLabel("Street:"));
        customerPanel.add(txtStreet);
        customerPanel.add(new JLabel("City:"));
        customerPanel.add(txtCity);
        customerPanel.add(new JLabel("State:"));
        customerPanel.add(txtState);
        customerPanel.add(new JLabel("Zip:"));
        customerPanel.add(txtZip);

        JButton btnCreateInvoice = new JButton("Create Invoice");
        customerPanel.add(btnCreateInvoice);

        // -----------------------------
        // MIDDLE PANEL - PRODUCT INPUT
        // -----------------------------
        JPanel productPanel = new JPanel(new GridLayout(4, 2));
        productPanel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));

        txtProduct = new JTextField();
        txtPrice = new JTextField();
        txtQuantity = new JTextField();

        productPanel.add(new JLabel("Product Name:"));
        productPanel.add(txtProduct);
        productPanel.add(new JLabel("Unit Price:"));
        productPanel.add(txtPrice);
        productPanel.add(new JLabel("Quantity:"));
        productPanel.add(txtQuantity);

        JButton btnAddItem = new JButton("Add Item");
        productPanel.add(btnAddItem);

        // -----------------------------
        // BOTTOM PANEL - OUTPUT
        // -----------------------------
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtOutput);
        scroll.setBorder(BorderFactory.createTitledBorder("Invoice Output"));

        // Add Panels to Frame
        add(customerPanel, BorderLayout.NORTH);
        add(productPanel, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // -----------------------------
        // BUTTON ACTIONS
        // -----------------------------

        // Create invoice from customer address
        btnCreateInvoice.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText();
                String street = txtStreet.getText();
                String city = txtCity.getText();
                String state = txtState.getText();
                String zip = txtZip.getText();

                CustomerAddress addr = new CustomerAddress(name, street, city, state, zip);
                invoice = new Invoice(addr);

                txtOutput.setText("Invoice Created!\n");
            }
        });

        // Add line item to invoice
        btnAddItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (invoice == null) {
                    JOptionPane.showMessageDialog(null, "Create an invoice first.");
                    return;
                }

                String prodName = txtProduct.getText();
                double price = Double.parseDouble(txtPrice.getText());
                int qty = Integer.parseInt(txtQuantity.getText());

                Product p = new Product(prodName, price);
                LineItem item = new LineItem(p, qty);
                invoice.addItem(item);

                displayInvoice();
            }
        });
    }

    // -----------------------------
    // Display Invoice in Text Area
    // -----------------------------
    private void displayInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================\n");
        sb.append("              INVOICE\n");
        sb.append("====================================\n\n");

        sb.append("Customer:\n");
        sb.append(invoice.getAddress().toString()).append("\n\n");

        sb.append("------------------------------------\n");
        sb.append("Items:\n");

        for (LineItem li : invoice.getItems()) {
            sb.append(li.getProduct().getName())
                    .append("  |  Qty: ")
                    .append(li.getQuantity())
                    .append("  |  Price: $")
                    .append(String.format("%.2f", li.getProduct().getUnitPrice()))
                    .append("  |  Total: $")
                    .append(String.format("%.2f", li.getTotal()))
                    .append("\n");
        }

        sb.append("------------------------------------\n");
        sb.append("TOTAL AMOUNT DUE: $")
                .append(String.format("%.2f", invoice.getTotal()))
                .append("\n");

        txtOutput.setText(sb.toString());
    }

    // -----------------------------
    // MAIN METHOD
    // -----------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InvoiceFrame().setVisible(true);
        });
    }
}
