package aproje;

import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class GUIMode1 extends JFrame implements ActionListener {

    private CRS crs = null;
    private Hospital bagcilar = new Hospital(11, "Bagcilar");
    private Hospital capa = new Hospital(12, "Capa");
    private Section dermatology = new Section(1, "Dermatology");
    private Section neurology = new Section(2, "Neurology");
    private Section cardiology = new Section(3, "Cardiology");
    private Section psychiatry = new Section(4, "Psychiatry");
    private Doctor profsmith = new Doctor("Prof. Smith", 234078, 117, 7);
    private Doctor drkoctepe = new Doctor("Dr. Koctepe", 321942, 238, 5);
    private  Doctor docdrarslan = new Doctor("Doc. Dr. Arslan", 117565, 311, 6);
    private Doctor drkirmaz = new Doctor("Dr. Kirmaz", 112245, 341, 6);
    private Doctor profayturk= new Doctor("Prof. Ayturk", 825211, 923, 8);

    private JButton submitButton = new JButton("Submit");
    private JFrame frame = new JFrame("Patient Reservation System");
    private JComboBox<String> hospitalComboBox;
    private JComboBox<String> sectionComboBox;
    private JComboBox<Section> sectionComboBox2;
    private JTextArea resultArea;
    private JPanel panel;
    private JLabel hospitalLabel, sectionLabel;

    private Hospital selectedHospital;
    private Section selectedSection;

    GUIMode1(){
        resultArea = new JTextArea(5, 20);
        resultArea.setEditable(false);
        try {
            crs = CRS.loadTablesFromDisk("reservations.txt");
            resultArea.setText("Patients and rendezvous successfully loaded.");
        } catch (Exception e) {
            resultArea.setText("Error loading data: " + e.getMessage());
            e.printStackTrace();
            crs = new CRS();
        }
        
        psychiatry.addDoctor(drkirmaz);
        neurology.addDoctor(drkoctepe);
        dermatology.addDoctor(profayturk);
        cardiology.addDoctor(docdrarslan);
        dermatology.addDoctor(profsmith);
        
        bagcilar.addSection(dermatology);
        bagcilar.addSection(cardiology);
        capa.addSection(neurology);
        capa.addSection(psychiatry);
        
        crs.addHospital(bagcilar, 11);
        crs.addHospital(capa, 12);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        panel = new JPanel(new GridLayout(5, 2, 10, 10));

        hospitalLabel = new JLabel("Hospital Name:");
        hospitalComboBox = new JComboBox<>(new String[]{bagcilar.getName(), capa.getName()});
        sectionLabel = new JLabel("Section:");
        sectionComboBox = new JComboBox<>(new String[]{});
        sectionComboBox2 = new JComboBox<>();
        
        hospitalComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sectionComboBox.removeAllItems();
                sectionComboBox2.removeAllItems();
                selectedHospital = hospitalComboBox.getSelectedItem().equals(bagcilar.getName()) ? bagcilar : capa;
                for (Section section : selectedHospital.getSections()) {
                    sectionComboBox.addItem(section.getName());
                    sectionComboBox2.addItem(section);
                }
            }
        });

        submitButton.addActionListener(this);

        panel.add(hospitalLabel);
        panel.add(hospitalComboBox);
        panel.add(sectionLabel);
        panel.add(sectionComboBox);
        panel.add(new JLabel());
        panel.add(submitButton);
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.getContentPane().add(new JScrollPane(resultArea), BorderLayout.SOUTH);
        frame.setVisible(true);
        hospitalComboBox.setSelectedIndex(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            selectedSection = (Section) sectionComboBox2.getItemAt(sectionComboBox.getSelectedIndex());
            frame.dispose();
            new GUIMode2(selectedHospital, selectedSection, crs);
        }
    }
}
