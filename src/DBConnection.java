// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import javax.swing.table.TableRowSorter;
// import javax.swing.event.DocumentEvent;
// import javax.swing.event.DocumentListener;
// import java.awt.*;
// import java.sql.*;

// public class DBConnection extends JFrame {

//     JTextField nameField, usnField, deptField, emailField, phoneField;
//     JTextField searchField;
//     JComboBox<EventItem> eventBox;

//     JTable table;
//     DefaultTableModel model;
//     TableRowSorter<DefaultTableModel> sorter;

//     Connection con;
//     int selectedRegistrationId = -1;

//     // Change this to your own MySQL password.
//     final String DB_PASSWORD = "NehaKalharam@2007!";

//     DBConnection() {
//         setTitle("College Fest | Registration System");
//         setSize(1050, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//         setLayout(new BorderLayout(15, 15));
//         getContentPane().setBackground(new Color(245, 247, 250));

//         add(createHeader(), BorderLayout.NORTH);
//         add(createMainPanel(), BorderLayout.CENTER);

//         connectDatabase();

//         if (con != null) {
//             loadEvents();
//             loadRegistrations();
//         }

//         setVisible(true);
//     }

//     JPanel createHeader() {
//         JPanel panel = new JPanel(new BorderLayout());
//         panel.setBackground(new Color(31, 41, 55));
//         panel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

//         JLabel title = new JLabel("COLLEGE FEST");
//         title.setForeground(Color.WHITE);
//         title.setFont(new Font("Arial", Font.BOLD, 24));

//         JLabel subtitle = new JLabel("Event Registration Management");
//         subtitle.setForeground(new Color(210, 220, 230));
//         subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

//         JPanel text = new JPanel(new GridLayout(2, 1));
//         text.setOpaque(false);
//         text.add(title);
//         text.add(subtitle);

//         panel.add(text, BorderLayout.WEST);
//         return panel;
//     }

//     JPanel createMainPanel() {
//         JPanel main = new JPanel(new BorderLayout(15, 15));
//         main.setBackground(new Color(245, 247, 250));
//         main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

//         main.add(createFormPanel(), BorderLayout.WEST);
//         main.add(createTablePanel(), BorderLayout.CENTER);

//         return main;
//     }

//     JPanel createFormPanel() {
//         JPanel panel = new JPanel(new GridBagLayout());
//         panel.setPreferredSize(new Dimension(310, 0));
//         panel.setBackground(Color.WHITE);
//         panel.setBorder(BorderFactory.createCompoundBorder(
//             BorderFactory.createLineBorder(new Color(225, 230, 235)),
//             BorderFactory.createEmptyBorder(15, 15, 15, 15)
//         ));

//         GridBagConstraints g = new GridBagConstraints();
//         g.insets = new Insets(7, 3, 7, 3);
//         g.fill = GridBagConstraints.HORIZONTAL;
//         g.weightx = 1;
//         g.gridx = 0;

//         JLabel heading = new JLabel("Student Details");
//         heading.setFont(new Font("Arial", Font.BOLD, 18));
//         addFormComponent(panel, heading, g, 0);

//         nameField = new JTextField(18);
//         usnField = new JTextField(18);
//         deptField = new JTextField(18);
//         emailField = new JTextField(18);
//         phoneField = new JTextField(18);
//         eventBox = new JComboBox<>();

//         addFormComponent(panel, new JLabel("Student Name"), g, 1);
//         addFormComponent(panel, nameField, g, 2);
//         addFormComponent(panel, new JLabel("USN"), g, 3);
//         addFormComponent(panel, usnField, g, 4);
//         addFormComponent(panel, new JLabel("Department"), g, 5);
//         addFormComponent(panel, deptField, g, 6);
//         addFormComponent(panel, new JLabel("Email"), g, 7);
//         addFormComponent(panel, emailField, g, 8);
//         addFormComponent(panel, new JLabel("Phone"), g, 9);
//         addFormComponent(panel, phoneField, g, 10);
//         addFormComponent(panel, new JLabel("Select Event"), g, 11);
//         addFormComponent(panel, eventBox, g, 12);

//         JButton addButton = createButton("Add Registration");
//         JButton updateButton = createButton("Update");
//         JButton deleteButton = createButton("Delete");
//         JButton clearButton = createButton("Clear");

//         addButton.addActionListener(e -> addRegistration());
//         updateButton.addActionListener(e -> updateRegistration());
//         deleteButton.addActionListener(e -> deleteRegistration());
//         clearButton.addActionListener(e -> clearForm());

//         JPanel buttons = new JPanel(new GridLayout(2, 2, 7, 7));
//         buttons.setOpaque(false);
//         buttons.add(addButton);
//         buttons.add(updateButton);
//         buttons.add(deleteButton);
//         buttons.add(clearButton);

//         addFormComponent(panel, buttons, g, 13);

//         return panel;
//     }

//     void addFormComponent(JPanel panel, Component component,
//                           GridBagConstraints g, int y) {
//         g.gridy = y;
//         panel.add(component, g);
//     }

//     JPanel createTablePanel() {
//         JPanel panel = new JPanel(new BorderLayout(10, 10));
//         panel.setBackground(Color.WHITE);
//         panel.setBorder(BorderFactory.createCompoundBorder(
//             BorderFactory.createLineBorder(new Color(225, 230, 235)),
//             BorderFactory.createEmptyBorder(15, 15, 15, 15)
//         ));

//         JLabel heading = new JLabel("Registered Students");
//         heading.setFont(new Font("Arial", Font.BOLD, 18));

//         searchField = new JTextField(20);
//         searchField.setToolTipText("Search by name, USN or event");

//         JPanel top = new JPanel(new BorderLayout(10, 10));
//         top.setOpaque(false);
//         top.add(heading, BorderLayout.WEST);
//         top.add(searchField, BorderLayout.EAST);

//         String[] columns = {
//             "Reg ID", "Name", "USN", "Department",
//             "Email", "Phone", "Event"
//         };

//         model = new DefaultTableModel(columns, 0) {
//             public boolean isCellEditable(int row, int column) {
//                 return false;
//             }
//         };

//         table = new JTable(model);
//         table.setRowHeight(27);
//         table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//         table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

//         sorter = new TableRowSorter<>(model);
//         table.setRowSorter(sorter);

//         table.getSelectionModel().addListSelectionListener(e -> {
//             if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
//                 fillFormFromTable();
//             }
//         });

//         searchField.getDocument().addDocumentListener(new DocumentListener() {
//             public void insertUpdate(DocumentEvent e) { filterTable(); }
//             public void removeUpdate(DocumentEvent e) { filterTable(); }
//             public void changedUpdate(DocumentEvent e) { filterTable(); }
//         });

//         panel.add(top, BorderLayout.NORTH);
//         panel.add(new JScrollPane(table), BorderLayout.CENTER);

//         return panel;
//     }

//     JButton createButton(String text) {
//         JButton button = new JButton(text);
//         button.setFocusPainted(false);
//         button.setBackground(new Color(37, 99, 235));
//         button.setForeground(Color.WHITE);
//         button.setFont(new Font("Arial", Font.BOLD, 12));
//         return button;
//     }

//     void connectDatabase() {
//         try {
//             String url = "jdbc:mysql://localhost:3306/CollegeFestDB";
//             con = DriverManager.getConnection(url, "root", DB_PASSWORD);
//             System.out.println("Database Connected Successfully!");
//         } catch (SQLException e) {
//             JOptionPane.showMessageDialog(this,
//                 "Database connection failed:\n" + e.getMessage());
//         }
//     }

//     void loadEvents() {
//         try {
//             eventBox.removeAllItems();

//             String sql = "SELECT event_id, event_name FROM Events";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 eventBox.addItem(new EventItem(
//                     rs.getInt("event_id"),
//                     rs.getString("event_name")
//                 ));
//             }

//             rs.close();
//             ps.close();

//             if (eventBox.getItemCount() == 0) {
//                 JOptionPane.showMessageDialog(this,
//                     "No events found. Please insert events into the Events table.");
//             }

//         } catch (SQLException e) {
//             showError(e);
//         }
//     }

//     void loadRegistrations() {
//         model.setRowCount(0);

//         String sql = "SELECT r.registration_id, s.name, s.usn, " +
//             "s.department, s.email, s.phone, e.event_name " +
//             "FROM Registrations r " +
//             "JOIN Students s ON r.student_id = s.student_id " +
//             "JOIN Events e ON r.event_id = e.event_id " +
//             "ORDER BY r.registration_id";

//         try {
//             PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 model.addRow(new Object[] {
//                     rs.getInt("registration_id"),
//                     rs.getString("name"),
//                     rs.getString("usn"),
//                     rs.getString("department"),
//                     rs.getString("email"),
//                     rs.getString("phone"),
//                     rs.getString("event_name")
//                 });
//             }

//             rs.close();
//             ps.close();

//         } catch (SQLException e) {
//             showError(e);
//         }
//     }

//     boolean validateForm() {
//         if (nameField.getText().trim().isEmpty()
//             || usnField.getText().trim().isEmpty()
//             || deptField.getText().trim().isEmpty()
//             || emailField.getText().trim().isEmpty()
//             || phoneField.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this,
//                 "Please fill in all student details.");
//             return false;
//         }

//         if (!emailField.getText().trim().matches(
//             "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
//             JOptionPane.showMessageDialog(this, "Enter a valid email.");
//             return false;
//         }

//         if (!phoneField.getText().trim().matches("[0-9]{10,15}")) {
//             JOptionPane.showMessageDialog(this,
//                 "Phone number must contain 10 to 15 digits.");
//             return false;
//         }

//         if (eventBox.getSelectedItem() == null) {
//             JOptionPane.showMessageDialog(this, "Please select an event.");
//             return false;
//         }

//         return true;
//     }

//     void addRegistration() {
//         if (!validateForm()) return;

//         try {
//             con.setAutoCommit(false);

//             String studentSql = "INSERT INTO Students " +
//                 "(name, usn, department, email, phone) " +
//                 "VALUES (?, ?, ?, ?, ?)";

//             PreparedStatement studentPs = con.prepareStatement(
//                 studentSql, Statement.RETURN_GENERATED_KEYS);

//             setStudentValues(studentPs);
//             studentPs.executeUpdate();

//             ResultSet keys = studentPs.getGeneratedKeys();
//             keys.next();
//             int studentId = keys.getInt(1);

//             EventItem event = (EventItem) eventBox.getSelectedItem();

//             String registrationSql = "INSERT INTO Registrations " +
//                 "(student_id, event_id, registration_date) VALUES (?, ?, ?)";

//             PreparedStatement regPs = con.prepareStatement(registrationSql);
//             regPs.setInt(1, studentId);
//             regPs.setInt(2, event.id);
//             regPs.setDate(3, new Date(System.currentTimeMillis()));
//             regPs.executeUpdate();

//             con.commit();
//             con.setAutoCommit(true);

//             JOptionPane.showMessageDialog(this,
//                 "Registration added successfully!");
//             clearForm();
//             loadRegistrations();

//         } catch (SQLException e) {
//             try {
//                 con.rollback();
//                 con.setAutoCommit(true);
//             } catch (SQLException ex) {
//                 showError(ex);
//             }
//             showError(e);
//         }
//     }

//     void updateRegistration() {
//         if (selectedRegistrationId == -1) {
//             JOptionPane.showMessageDialog(this,
//                 "Select a registration from the table first.");
//             return;
//         }

//         if (!validateForm()) return;

//         try {
//             con.setAutoCommit(false);

//             int studentId = getStudentId(selectedRegistrationId);

//             String studentSql = "UPDATE Students SET name=?, usn=?, " +
//                 "department=?, email=?, phone=? WHERE student_id=?";

//             PreparedStatement studentPs = con.prepareStatement(studentSql);
//             setStudentValues(studentPs);
//             studentPs.setInt(6, studentId);
//             studentPs.executeUpdate();

//             EventItem event = (EventItem) eventBox.getSelectedItem();

//             String regSql = "UPDATE Registrations SET event_id=? " +
//                 "WHERE registration_id=?";

//             PreparedStatement regPs = con.prepareStatement(regSql);
//             regPs.setInt(1, event.id);
//             regPs.setInt(2, selectedRegistrationId);
//             regPs.executeUpdate();

//             con.commit();
//             con.setAutoCommit(true);

//             JOptionPane.showMessageDialog(this,
//                 "Registration updated successfully!");
//             clearForm();
//             loadRegistrations();

//         } catch (SQLException e) {
//             try {
//                 con.rollback();
//                 con.setAutoCommit(true);
//             } catch (SQLException ex) {
//                 showError(ex);
//             }
//             showError(e);
//         }
//     }

//     void deleteRegistration() {
//         if (selectedRegistrationId == -1) {
//             JOptionPane.showMessageDialog(this,
//                 "Select a registration from the table first.");
//             return;
//         }

//         int choice = JOptionPane.showConfirmDialog(this,
//             "Are you sure you want to delete this registration?",
//             "Confirm Delete", JOptionPane.YES_NO_OPTION);

//         if (choice != JOptionPane.YES_OPTION) return;

//         try {
//             String sql = "DELETE FROM Registrations WHERE registration_id=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setInt(1, selectedRegistrationId);
//             ps.executeUpdate();

//             JOptionPane.showMessageDialog(this,
//                 "Registration deleted successfully!");

//             clearForm();
//             loadRegistrations();

//         } catch (SQLException e) {
//             showError(e);
//         }
//     }

//     int getStudentId(int registrationId) throws SQLException {
//         String sql = "SELECT student_id FROM Registrations " +
//             "WHERE registration_id=?";

//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setInt(1, registrationId);

//         ResultSet rs = ps.executeQuery();

//         if (rs.next()) {
//             return rs.getInt("student_id");
//         }

//         throw new SQLException("Registration not found.");
//     }

//     void setStudentValues(PreparedStatement ps) throws SQLException {
//         ps.setString(1, nameField.getText().trim());
//         ps.setString(2, usnField.getText().trim());
//         ps.setString(3, deptField.getText().trim());
//         ps.setString(4, emailField.getText().trim());
//         ps.setString(5, phoneField.getText().trim());
//     }

//     void fillFormFromTable() {
//         int row = table.convertRowIndexToModel(table.getSelectedRow());

//         selectedRegistrationId =
//             Integer.parseInt(model.getValueAt(row, 0).toString());

//         nameField.setText(model.getValueAt(row, 1).toString());
//         usnField.setText(model.getValueAt(row, 2).toString());
//         deptField.setText(model.getValueAt(row, 3).toString());
//         emailField.setText(model.getValueAt(row, 4).toString());
//         phoneField.setText(model.getValueAt(row, 5).toString());

//         String eventName = model.getValueAt(row, 6).toString();

//         for (int i = 0; i < eventBox.getItemCount(); i++) {
//             if (eventBox.getItemAt(i).name.equals(eventName)) {
//                 eventBox.setSelectedIndex(i);
//                 break;
//             }
//         }
//     }

//     void filterTable() {
//         String text = searchField.getText().trim();

//         if (text.isEmpty()) {
//             sorter.setRowFilter(null);
//         } else {
//             sorter.setRowFilter(
//                 RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text))
//             );
//         }
//     }

//     void clearForm() {
//         nameField.setText("");
//         usnField.setText("");
//         deptField.setText("");
//         emailField.setText("");
//         phoneField.setText("");

//         if (eventBox.getItemCount() > 0) {
//             eventBox.setSelectedIndex(0);
//         }

//         selectedRegistrationId = -1;
//         table.clearSelection();
//     }

//     void showError(SQLException e) {
//         JOptionPane.showMessageDialog(this,
//             "Database error: " + e.getMessage());
//     }

//     static class EventItem {
//         int id;
//         String name;

//         EventItem(int id, String name) {
//             this.id = id;
//             this.name = name;
//         }

//         public String toString() {
//             return name;
//         }
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> new DBConnection());
//     }
// }


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.*;

public class DBConnection extends JFrame {

    JTextField nameField, usnField, deptField, emailField, phoneField;
    JTextField searchField;
    JComboBox<EventItem> eventBox;

    JTable table;
    DefaultTableModel model;
    TableRowSorter<DefaultTableModel> sorter;

    Connection con;
    int selectedRegistrationId = -1;

    // Enter your MySQL password here
    final String DB_PASSWORD = "NehaKalharam@2007!";

    DBConnection() {
        setTitle("College Fest | Registration System");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        connectDatabase();

        if (con != null) {
            loadEvents();
            loadRegistrations();
        }

        setVisible(true);
    }

    JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(31, 41, 55));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("COLLEGE FEST");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel("Event Registration Management");
        subtitle.setForeground(new Color(210, 220, 230));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel text = new JPanel(new GridLayout(2, 1));
        text.setOpaque(false);
        text.add(title);
        text.add(subtitle);

        panel.add(text, BorderLayout.WEST);
        return panel;
    }

    JPanel createMainPanel() {
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(new Color(245, 247, 250));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        main.add(createFormPanel(), BorderLayout.WEST);
        main.add(createTablePanel(), BorderLayout.CENTER);

        return main;
    }

    JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(310, 0));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 3, 7, 3);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.gridx = 0;

        JLabel heading = new JLabel("Student Details");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        addFormComponent(panel, heading, g, 0);

        nameField = new JTextField(18);
        usnField = new JTextField(18);
        deptField = new JTextField(18);
        emailField = new JTextField(18);
        phoneField = new JTextField(18);
        eventBox = new JComboBox<>();

        addFormComponent(panel, new JLabel("Student Name"), g, 1);
        addFormComponent(panel, nameField, g, 2);
        addFormComponent(panel, new JLabel("USN"), g, 3);
        addFormComponent(panel, usnField, g, 4);
        addFormComponent(panel, new JLabel("Department"), g, 5);
        addFormComponent(panel, deptField, g, 6);
        addFormComponent(panel, new JLabel("Email"), g, 7);
        addFormComponent(panel, emailField, g, 8);
        addFormComponent(panel, new JLabel("Phone"), g, 9);
        addFormComponent(panel, phoneField, g, 10);
        addFormComponent(panel, new JLabel("Select Event"), g, 11);
        addFormComponent(panel, eventBox, g, 12);

        JButton addButton = createButton("Add Registration");
        JButton updateButton = createButton("Update");
        JButton deleteButton = createButton("Delete");
        JButton clearButton = createButton("Clear");

        addButton.addActionListener(e -> addRegistration());
        updateButton.addActionListener(e -> updateRegistration());
        deleteButton.addActionListener(e -> deleteRegistration());
        clearButton.addActionListener(e -> clearForm());

        JPanel buttons = new JPanel(new GridLayout(2, 2, 7, 7));
        buttons.setOpaque(false);
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        addFormComponent(panel, buttons, g, 13);

        return panel;
    }

    void addFormComponent(JPanel panel, Component component,
                          GridBagConstraints g, int y) {
        g.gridy = y;
        panel.add(component, g);
    }

    JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel heading = new JLabel("Registered Students");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        searchField = new JTextField(20);
        searchField.setToolTipText("Search by name, USN or event");

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setOpaque(false);
        top.add(heading, BorderLayout.WEST);
        top.add(searchField, BorderLayout.EAST);

        String[] columns = {
            "Reg ID", "Name", "USN", "Department",
            "Email", "Phone", "Event"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(27);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillFormFromTable();
            }
        });

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(37, 99, 235));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    void connectDatabase() {
        try {
            String url = "jdbc:mysql://localhost:3306/CollegeFestDB";

            con = DriverManager.getConnection(
                url, "root", DB_PASSWORD
            );

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Database connection failed:\n" + e.getMessage());
        }
    }

    void loadEvents() {
        try {
            eventBox.removeAllItems();

            String sql = "SELECT event_id, event_name FROM Events";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                eventBox.addItem(new EventItem(
                    rs.getInt("event_id"),
                    rs.getString("event_name")
                ));
            }

            rs.close();
            ps.close();

            if (eventBox.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this,
                    "No events found. Please insert events into the Events table.");
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    void loadRegistrations() {
        model.setRowCount(0);

        String sql = "SELECT r.registration_id, s.name, s.usn, " +
            "s.department, s.email, s.phone, e.event_name " +
            "FROM Registrations r " +
            "JOIN Students s ON r.student_id = s.student_id " +
            "JOIN Events e ON r.event_id = e.event_id " +
            "ORDER BY r.registration_id";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("registration_id"),
                    rs.getString("name"),
                    rs.getString("usn"),
                    rs.getString("department"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("event_name")
                });
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            showError(e);
        }
    }

    boolean validateForm() {

        if (nameField.getText().trim().isEmpty()
            || usnField.getText().trim().isEmpty()
            || deptField.getText().trim().isEmpty()
            || emailField.getText().trim().isEmpty()
            || phoneField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please fill in all student details.");
            return false;
        }

        // NAME VALIDATION: only letters and spaces
        if (!nameField.getText().trim().matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this,
                "Name should contain only letters and spaces.");
            nameField.requestFocus();
            return false;
        }

        // EMAIL VALIDATION
        if (!emailField.getText().trim().matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid email.");
            emailField.requestFocus();
            return false;
        }

        // PHONE VALIDATION
        if (!phoneField.getText().trim().matches("[0-9]{10,15}")) {
            JOptionPane.showMessageDialog(this,
                "Phone number must contain 10 to 15 digits.");
            phoneField.requestFocus();
            return false;
        }

        // EVENT VALIDATION
        if (eventBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                "Please select an event.");
            return false;
        }

        return true;
    }

    void addRegistration() {
        if (!validateForm()) return;

        try {
            con.setAutoCommit(false);

            String studentSql = "INSERT INTO Students " +
                "(name, usn, department, email, phone) " +
                "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement studentPs = con.prepareStatement(
                studentSql, Statement.RETURN_GENERATED_KEYS
            );

            setStudentValues(studentPs);
            studentPs.executeUpdate();

            ResultSet keys = studentPs.getGeneratedKeys();
            keys.next();
            int studentId = keys.getInt(1);

            keys.close();
            studentPs.close();

            EventItem event = (EventItem) eventBox.getSelectedItem();

            String registrationSql = "INSERT INTO Registrations " +
                "(student_id, event_id, registration_date) VALUES (?, ?, ?)";

            PreparedStatement regPs = con.prepareStatement(registrationSql);

            regPs.setInt(1, studentId);
            regPs.setInt(2, event.id);
            regPs.setDate(3, new Date(System.currentTimeMillis()));

            regPs.executeUpdate();
            regPs.close();

            con.commit();
            con.setAutoCommit(true);

            JOptionPane.showMessageDialog(this,
                "Registration added successfully!");

            clearForm();
            loadRegistrations();

        } catch (SQLException e) {
            try {
                con.rollback();
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                showError(ex);
            }

            showError(e);
        }
    }

    void updateRegistration() {

        if (selectedRegistrationId == -1) {
            JOptionPane.showMessageDialog(this,
                "Select a registration from the table first.");
            return;
        }

        if (!validateForm()) return;

        try {
            con.setAutoCommit(false);

            int studentId = getStudentId(selectedRegistrationId);

            String studentSql = "UPDATE Students SET name=?, usn=?, " +
                "department=?, email=?, phone=? WHERE student_id=?";

            PreparedStatement studentPs = con.prepareStatement(studentSql);

            setStudentValues(studentPs);
            studentPs.setInt(6, studentId);
            studentPs.executeUpdate();
            studentPs.close();

            EventItem event = (EventItem) eventBox.getSelectedItem();

            String regSql = "UPDATE Registrations SET event_id=? " +
                "WHERE registration_id=?";

            PreparedStatement regPs = con.prepareStatement(regSql);

            regPs.setInt(1, event.id);
            regPs.setInt(2, selectedRegistrationId);
            regPs.executeUpdate();
            regPs.close();

            con.commit();
            con.setAutoCommit(true);

            JOptionPane.showMessageDialog(this,
                "Registration updated successfully!");

            clearForm();
            loadRegistrations();

        } catch (SQLException e) {
            try {
                con.rollback();
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                showError(ex);
            }

            showError(e);
        }
    }

    void deleteRegistration() {

        if (selectedRegistrationId == -1) {
            JOptionPane.showMessageDialog(this,
                "Select a registration from the table first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this registration?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (choice != JOptionPane.YES_OPTION) return;

        try {
            String sql = "DELETE FROM Registrations WHERE registration_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, selectedRegistrationId);

            int rowsDeleted = ps.executeUpdate();
            ps.close();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(this,
                    "Registration deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Registration not found.");
            }

            clearForm();
            loadRegistrations();

        } catch (SQLException e) {
            showError(e);
        }
    }

    int getStudentId(int registrationId) throws SQLException {

        String sql = "SELECT student_id FROM Registrations " +
            "WHERE registration_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, registrationId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int studentId = rs.getInt("student_id");
            rs.close();
            ps.close();
            return studentId;
        }

        rs.close();
        ps.close();

        throw new SQLException("Registration not found.");
    }

    void setStudentValues(PreparedStatement ps) throws SQLException {
        ps.setString(1, nameField.getText().trim());
        ps.setString(2, usnField.getText().trim());
        ps.setString(3, deptField.getText().trim());
        ps.setString(4, emailField.getText().trim());
        ps.setString(5, phoneField.getText().trim());
    }

    void fillFormFromTable() {

        int row = table.convertRowIndexToModel(table.getSelectedRow());

        selectedRegistrationId =
            Integer.parseInt(model.getValueAt(row, 0).toString());

        nameField.setText(model.getValueAt(row, 1).toString());
        usnField.setText(model.getValueAt(row, 2).toString());
        deptField.setText(model.getValueAt(row, 3).toString());
        emailField.setText(model.getValueAt(row, 4).toString());
        phoneField.setText(model.getValueAt(row, 5).toString());

        String eventName = model.getValueAt(row, 6).toString();

        for (int i = 0; i < eventBox.getItemCount(); i++) {
            if (eventBox.getItemAt(i).name.equals(eventName)) {
                eventBox.setSelectedIndex(i);
                break;
            }
        }
    }

    void filterTable() {

        String text = searchField.getText().trim();

        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(text)
                )
            );
        }
    }

    void clearForm() {

        nameField.setText("");
        usnField.setText("");
        deptField.setText("");
        emailField.setText("");
        phoneField.setText("");

        if (eventBox.getItemCount() > 0) {
            eventBox.setSelectedIndex(0);
        }

        selectedRegistrationId = -1;
        table.clearSelection();
    }

    void showError(SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Database error: " + e.getMessage());
    }

    static class EventItem {

        int id;
        String name;

        EventItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DBConnection());
    }
}
