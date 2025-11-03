package hospital;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Date;
import java.sql.Time;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("🏥 Hospital Appointment Calendar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Doctors", createDoctorPanel());
        tabs.addTab("Patients", createPatientPanel());
        tabs.addTab("Appointments", createAppointmentPanel());

        add(tabs);
        setVisible(true);
    }

    // ---------------------- DOCTORS TAB ----------------------
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JTextArea output = new JTextArea(15, 40);
        output.setEditable(false);
        JScrollPane scroll = new JScrollPane(output);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        JTextField nameField = new JTextField();
        JTextField specField = new JTextField();
        JButton addBtn = new JButton("➕ Add Doctor");
        JButton viewBtn = new JButton("👁 View Doctors");

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Specialization:"));
        form.add(specField);
        form.add(addBtn);
        form.add(viewBtn);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String spec = specField.getText().trim();

            if (name.isEmpty() || spec.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Please fill in all fields before adding a doctor.");
                return;
            }

            if (DoctorDAO.addDoctor(name, spec)) {
                JOptionPane.showMessageDialog(this, "✅ Doctor added successfully!");
                nameField.setText("");
                specField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Failed to add doctor. Try again.");
            }
        });

        viewBtn.addActionListener(e -> {
            output.setText("");
            for (String d : DoctorDAO.getDoctors()) {
                output.append(d + "\n");
            }
        });

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(form, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ---------------------- PATIENTS TAB ----------------------
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JTextArea output = new JTextArea(15, 40);
        output.setEditable(false);
        JScrollPane scroll = new JScrollPane(output);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JButton addBtn = new JButton("➕ Add Patient");
        JButton viewBtn = new JButton("👁 View Patients");

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Age:"));
        form.add(ageField);
        form.add(new JLabel("Gender:"));
        form.add(genderField);
        form.add(addBtn);
        form.add(viewBtn);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String gender = genderField.getText().trim();

            if (name.isEmpty() || ageText.isEmpty() || gender.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Please fill in all fields before adding a patient.");
                return;
            }

            try {
                int age = Integer.parseInt(ageText);
                if (age <= 0) {
                    JOptionPane.showMessageDialog(this, "⚠ Age must be a positive number.");
                    return;
                }

                Patient p = new Patient(name, age, gender);
                if (PatientDAO.addPatient(p)) {
                    JOptionPane.showMessageDialog(this, "✅ Patient added successfully!");
                    nameField.setText("");
                    ageField.setText("");
                    genderField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to add patient. Try again.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠ Invalid age format!");
            }
        });

        viewBtn.addActionListener(e -> {
            output.setText("");
            for (Patient p : PatientDAO.getPatients()) {
                output.append(p + "\n");
            }
        });

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(form, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ---------------------- APPOINTMENTS TAB ----------------------
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JTextArea output = new JTextArea(15, 40);
        output.setEditable(false);
        JScrollPane scroll = new JScrollPane(output);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField docField = new JTextField();
        JTextField patField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField timeField = new JTextField();
        JButton addBtn = new JButton("➕ Add Appointment");
        JButton viewBtn = new JButton("👁 View Appointments");

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Doctor ID:"), gbc);
        gbc.gridx = 1;
        form.add(docField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Patient ID:"), gbc);
        gbc.gridx = 1;
        form.add(patField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        form.add(dateField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        form.add(new JLabel("Time (HH:MM:SS):"), gbc);
        gbc.gridx = 1;
        form.add(timeField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        form.add(addBtn, gbc);
        gbc.gridx = 1;
        form.add(viewBtn, gbc);

        addBtn.addActionListener((ActionEvent e) -> {
            String docText = docField.getText().trim();
            String patText = patField.getText().trim();
            String dateText = dateField.getText().trim();
            String timeText = timeField.getText().trim();

            if (docText.isEmpty() || patText.isEmpty() || dateText.isEmpty() || timeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Please fill in all fields before adding an appointment.");
                return;
            }

            try {
                int docId = Integer.parseInt(docText);
                int patId = Integer.parseInt(patText);
                Date date = Date.valueOf(dateText);
                Time time = Time.valueOf(timeText);

                Appointment a = new Appointment(docId, patId, date, time);
                if (AppointmentDAO.addAppointment(a)) {
                    JOptionPane.showMessageDialog(this, "✅ Appointment added successfully!");
                    docField.setText("");
                    patField.setText("");
                    dateField.setText("");
                    timeField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to add appointment.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠ Doctor ID and Patient ID must be numbers!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "⚠ Invalid date or time format!");
            }
        });

        viewBtn.addActionListener(e -> {
            output.setText("");
            for (Appointment a : AppointmentDAO.getAppointments()) {
                output.append(a + "\n");
            }
        });

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(form, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ---------------------- MAIN ----------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}