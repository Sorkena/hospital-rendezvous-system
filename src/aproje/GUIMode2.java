package aproje;
import java.util.Date;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GUIMode2 extends JFrame {

    private Patient patient;
    private boolean result;
    private String name, id, date;
    private long national_id;
	private Date parsedDate;

    private JFrame frame;
    private JButton submitButton;
    private JComboBox<String> doctorComboBox;
    private JComboBox<Doctor> doctorComboBox2;
    private JPanel panel;
    private JLabel nameLabel, idLabel, doctorLabel, dateLabel;
    private JTextField dateField, nameField, idField;
    private JTextArea resultArea;

    private Doctor selectedDoctor;

    
    GUIMode2(Hospital selectedHospital, Section selectedSection, CRS crs){
        frame = new JFrame("Patient Reservation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        panel = new JPanel(new GridLayout(5, 2, 10, 10));
        
        nameLabel = new JLabel("Patient Name:");
        nameField = new JTextField();
        idLabel = new JLabel("National ID:");
        idField = new JTextField();
        doctorLabel = new JLabel("Doctor:");
        doctorComboBox = new JComboBox<>(new String[]{});
        doctorComboBox2 = new JComboBox<>();
        dateLabel = new JLabel("Date:");
        dateField = new JTextField("YYYY-MM-DD");
        submitButton = new JButton("Submit");
        resultArea = new JTextArea(5, 20);
        
        doctorComboBox.removeAllItems();
        doctorComboBox2.removeAllItems();
        for (Doctor doctor : selectedSection.listDoctors()) {
            doctorComboBox.addItem(doctor.getName());
            doctorComboBox2.addItem(doctor);
        }
    
        resultArea.setEditable(false);
    
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(idLabel);
        panel.add(idField);
        panel.add(doctorLabel);
        panel.add(doctorComboBox);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(new JLabel());
        panel.add(submitButton);

        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.getContentPane().add(new JScrollPane(resultArea), BorderLayout.SOUTH);
        

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              
                name = nameField.getText();
                id = idField.getText();
                selectedDoctor = (Doctor) doctorComboBox2.getItemAt(doctorComboBox.getSelectedIndex());
                date = dateField.getText();

                if (name.isEmpty() || id.isEmpty() || date.isEmpty()) {
                    resultArea.setText("All fields are required.");
                    return;
                }
                
                try {
                    national_id = Long.parseLong(id);
                    parsedDate = java.sql.Date.valueOf(date);
                    patient = new Patient(nameField.getText(), national_id);
                    crs.addPatient(patient, patient.getNational_id());
                    
                    result = crs.makeRendezvous(patient.getNational_id(), selectedHospital.getId(), selectedSection.getId(), selectedDoctor.getDiploma_id(), parsedDate);

                    if(result){
                    resultArea.setText("Reservation successful!\n" +
                            "Name: " + name + "\n" +
                            "National ID: " + national_id + "\n" +
                            "Doctor: " + selectedDoctor.getName() + "\n" +
                            "Date: " + parsedDate);
                            crs.saveTablesToDisk("reservations.txt");
                    }
                    else{
                        resultArea.setText("Reservation failed due to schedule confilct.");
                    }

                } catch (Exception ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }
            }
        });

        frame.setVisible(true);
    }
		
	}
 
    

