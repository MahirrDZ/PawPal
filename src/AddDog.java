import org.bson.types.ObjectId;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class AddDog extends JFrame {
    private JTextField nameField;
    private JButton AddDogButton;
    private JButton CancelButton;
    private JTextField AgeField;
    private JComboBox<String>  StatusCombo;
    private JComboBox<String> GenderCombo;
    private JComboBox<String>  SizeCombo;
    private JPanel mainPanel;
    private JTextField WeightField;
    private JTextField ArrivalDateField;
    private JTextField NotesField;
    private JComboBox<String> BreedComboBox;
    private JLabel Picture;

    private final DogCRUD dogCRUD; //Dodatna varijabla za DogCRUD
    private final PawPal pawPal; //Dodatna varijabla za PawPal
    private final ObjectId id; //Dodatna varijabla za ObjectId

    //Konstruktor
    public AddDog(DogCRUD dogCRUD, PawPal pawPal, ObjectId id) {

        this.pawPal=pawPal;
        this.dogCRUD = dogCRUD;
        this.id=id;

        //Dodavanje stavki u comboboxe
        GenderCombo.addItem("Muško");
        GenderCombo.addItem("Žensko");
        SizeCombo.addItem("Mali");
        SizeCombo.addItem("Srednji");
        SizeCombo.addItem("Veliki");
        StatusCombo.addItem("Dostupan");
        StatusCombo.addItem("Na liječenju");

        String[] Breeds = {
                "Mješanac",
                "Njemački ovčar",
                "Zlatni retriver",
                "Beagle",
                "Haski",
                "Jazavčar",
                "Francuski buldog"
        };

        for (String breed : Breeds) {
            BreedComboBox.addItem(breed);
        }
        BreedComboBox.setSelectedIndex(0);
        Picture.setIcon(new ImageIcon("Slike/mixed.png"));

        //Logika za odlučivanje dali je window za edit ili add
        if(id!=null){
            Dog dog=dogCRUD.getDogById(id);
            setTitle("Uredi psa");
            AddDogButton.setText("Uredi");
            StatusCombo.addItem("Udomljen");
            nameField.setText(dog.getName());
            AgeField.setText(String.valueOf(dog.getAge()));
            BreedComboBox.setSelectedItem(dog.getBreed());
            WeightField.setText(String.valueOf(dog.getWeight()));
            ArrivalDateField.setText(String.valueOf(dog.getArrivalDate()));
            NotesField.setText(dog.getNotes());
            GenderCombo.setSelectedItem(dog.getGender());
            SizeCombo.setSelectedItem(dog.getSize());
            StatusCombo.setSelectedItem(dog.getAdoptionStatus());
        }else {
            setTitle("Upiši psa");
        }

        //Postavke windowa
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setVisible(true);


        //Listeneri

        AddDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj();
                pawPal.loadData();
            }
        });

        CancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        BreedComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch (BreedComboBox.getSelectedItem().toString()) {
                    case "Mješanac":
                        Picture.setIcon(new ImageIcon("Slike/mixed.png"));
                        break;
                    case "Njemački ovčar":
                        Picture.setIcon(new ImageIcon("Slike/german_shepherd.png"));
                        break;
                    case "Zlatni retriver":
                        Picture.setIcon(new ImageIcon("Slike/golden.png"));
                        break;
                    case "Beagle":
                        Picture.setIcon(new ImageIcon("Slike/beagle.png"));
                        break;
                    case "Haski":
                        Picture.setIcon(new ImageIcon("Slike/husky.png"));
                        break;
                    case "Jazavčar":
                        Picture.setIcon(new ImageIcon("Slike/dachshund.png"));
                        break;
                    case "Francuski buldog":
                        Picture.setIcon(new ImageIcon("Slike/french_bulldog.png"));
                        break;

                }
            }
        });
    }

    //Metoda za dodavanje/edit psa
    public void dodaj() {
        int age;
        LocalDate date;
        double weight;
        String name = nameField.getText();
        String breed = BreedComboBox.getSelectedItem().toString();

        //Provjere

        //Provjera #1
        if (name.isEmpty() || breed.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Popuni sva polja.");
            return;
        }

        //Provjera #2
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

        //Provjera #3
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

        //Provjera #4
        try {
            String arrivalDate = ArrivalDateField.getText();
            date = LocalDate.parse(arrivalDate);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unesite validan datum dolaska!");
            return;
        }

        //Dodjeljivanje vrijednosti iz combobox-ova
        String gender= (String) GenderCombo.getSelectedItem();
        String size = (String) SizeCombo.getSelectedItem();
        String adoptionStatus = (String) StatusCombo.getSelectedItem();
        String notes = NotesField.getText();

        //Kreiranje Dog objekta
        Dog dog = new Dog(name,age,breed,gender,weight,
        size,date,adoptionStatus,notes);

        //Odlučivanje da li je dodavanje ili edit
        if(id!=null){
            dogCRUD.updateDog(id,dog);
        }else {
            dogCRUD.addDog(dog);
        }

        //Zatvaranje windowa
        dispose();
    }


}
