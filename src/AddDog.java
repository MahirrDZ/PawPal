import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class AddDog extends JFrame {
    private JTextField nameField;
    private JButton dodajPsaButton;
    private JButton otkažiDodavanjeButton;
    private JTextField DobField;
    private JComboBox StatusCombo;
    private JComboBox SpolCombo;
    private JComboBox VelicinaCombo;
    private JPanel mainPanel;
    private JTextField PasminaField;
    private JTextField TezinaField;
    private JTextField DatumDolaskaField;
    private JTextField NapomeneField;
    private DogCRUD dogCRUD;
    private PawPal pawPal;

    public AddDog(DogCRUD dogCRUD,PawPal pawPal) {
        this.pawPal=pawPal;
        this.dogCRUD = dogCRUD;
        SpolCombo.addItem("Male");
        SpolCombo.addItem("Female");
        VelicinaCombo.addItem("Small");
        VelicinaCombo.addItem("Medium");
        VelicinaCombo.addItem("Large");
        StatusCombo.addItem("Available");
        StatusCombo.addItem("Not Available");

        setTitle("Upiši psa");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setVisible(true);

        dodajPsaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj();
                pawPal.loadData();
            }
        });

        otkažiDodavanjeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }



    public void dodaj() {

        String name = nameField.getText();
        String breed = PasminaField.getText();

        if (name.isEmpty() || breed.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Popuni sva polja.");
            return;
        }
        int age = 0;
        try {
            age = Integer.parseInt(DobField.getText());
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Unesite validan broj godina!");
            return;
        }
        double weight = 0;
        try {
            weight = Double.parseDouble(TezinaField.getText());
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Unesite validnu tezinu!");
            return;
        }
        LocalDate date= null;
        try {
            String arrivalDate = DatumDolaskaField.getText();
            date = LocalDate.parse(arrivalDate);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unesite validan datum dolaska!");
            return;
        }

        String gender = (String) SpolCombo.getSelectedItem();
        String size = (String) VelicinaCombo.getSelectedItem();
        String adoptionStatus = (String) StatusCombo.getSelectedItem();
        String notes = NapomeneField.getText();

        Dog dog = new Dog(name,age,breed,gender,weight,
        size,date,adoptionStatus,notes);
        dogCRUD.addDog(dog);
        dispose();
    }
}
