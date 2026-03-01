package HospitalMangementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class DoctorModule extends JFrame {

    JTextField doctorField;
    JTable table;
    DefaultTableModel model;

    public DoctorModule() {
        setTitle("Doctor Module");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel doctorLabel = new JLabel("Doctor Name:");
        doctorLabel.setBounds(20, 20, 100, 25);
        add(doctorLabel);

        doctorField = new JTextField();
        doctorField.setBounds(130, 20, 200, 25);
        add(doctorField);

        JButton addBtn = new JButton("Add Doctor");
        addBtn.setBounds(350, 20, 120, 25);
        add(addBtn);

        // Table
        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Doctor", "Allocated Patients"});
        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 60, 540, 280);
        add(sp);

        // Add Doctor button
        addBtn.addActionListener(e -> addDoctor());

        // Load table initially
        viewDoctors();

        setVisible(true);
    }

    // Method to add doctor and refresh table
    private void addDoctor() {
        String doctorName = doctorField.getText().trim();
        if (!doctorName.isEmpty()) {
            if (PatientOperations.addDoctor(doctorName)) { // returns true if inserted
                JOptionPane.showMessageDialog(this, "Doctor Added!");
                doctorField.setText("");
                viewDoctors(); // refresh table automatically
            } else {
                JOptionPane.showMessageDialog(this, "Doctor already exists!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Enter Doctor Name!");
        }
    }

    // Method to view doctors and their patients
    private void viewDoctors() {
        try {
            model.setRowCount(0); // clear table
            ResultSet rs = PatientOperations.getDoctorsWithPatients(); // custom query
            boolean empty = true;
            while (rs.next()) {
                empty = false;
                String docName = rs.getString("dname");
                String patients = rs.getString("patients");
                model.addRow(new Object[]{docName, patients != null ? patients : "No patients"});
            }
            if (empty) {
                JOptionPane.showMessageDialog(this, "No doctors found in database!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new DoctorModule();
    }
}
