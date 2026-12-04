import org.bson.types.ObjectId;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class AddDog extends JFrame {
    private JTextField nameField;
    private JButton dodajPsaButton;
    private JButton otkažiDodavanjeButton;
    private JTextField AgeField;
    private JComboBox StatusCombo;
    private JComboBox GenderCombo;
    private JComboBox SizeCombo;
    private JPanel mainPanel;
    private JTextField BreedField;
    private JTextField WeightField;
    private JTextField ArrivalDateField;
    private JTextField NotesField;
    private DogCRUD dogCRUD;
    private PawPal pawPal;
    private ObjectId id;
    public AddDog(DogCRUD dogCRUD, PawPal pawPal, ObjectId id) {
        this.pawPal=pawPal;
        this.dogCRUD = dogCRUD;
        this.id=id;

        GenderCombo.addItem("Muško");
        GenderCombo.addItem("Žensko");
        SizeCombo.addItem("Mali");
        SizeCombo.addItem("Srednji");
        SizeCombo.addItem("Veliki");
        StatusCombo.addItem("Dostupan");
        StatusCombo.addItem("Nije dostupan");
        if(id!=null){
            Dog dog=dogCRUD.getDogById(id);
            setTitle("Uredi psa");
            dodajPsaButton.setText("Uredi");

            nameField.setText(dog.getName());
            AgeField.setText(String.valueOf(dog.getAge()));
            BreedField.setText(dog.getBreed());
            WeightField.setText(String.valueOf(dog.getWeight()));
            ArrivalDateField.setText(String.valueOf(dog.getArrivalDate()));
            NotesField.setText(dog.getNotes());
            GenderCombo.setSelectedItem(dog.getGender());
            SizeCombo.setSelectedItem(dog.getSize());
            StatusCombo.setSelectedItem(dog.getAdoptionStatus());
        }else {
            setTitle("Upiši psa");
        }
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
        String breed = BreedField.getText();

        if (name.isEmpty() || breed.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Popuni sva polja.");
            return;
        }
        int age = 0;
        try {
            age = Integer.parseInt(AgeField.getText());
            if (age < 0) {
                JOptionPane.showMessageDialog(null, "Godine ne mogu biti negativne!");
                return;
            }
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Unesite validan broj godina!");
            return;
        }
        double weight = 0;
        try {
            weight = Double.parseDouble(WeightField.getText());
            if (weight < 0) {
                JOptionPane.showMessageDialog(null, "Tezine ne mogu biti negativne!");
                return;
            }
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Unesite validnu tezinu!");
            return;
        }
        LocalDate date= null;
        try {
            String arrivalDate = ArrivalDateField.getText();
            date = LocalDate.parse(arrivalDate);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unesite validan datum dolaska!");
            return;
        }

        String gender= (String) GenderCombo.getSelectedItem();
        String size = (String) SizeCombo.getSelectedItem();
        String adoptionStatus = (String) StatusCombo.getSelectedItem();
        String notes = NotesField.getText();

        Dog dog = new Dog(name,age,breed,gender,weight,
        size,date,adoptionStatus,notes);
        if(id!=null){
            dogCRUD.updateDog(id,dog);
        }else {
            dogCRUD.addDog(dog);
        }
        dispose();
    }
}
