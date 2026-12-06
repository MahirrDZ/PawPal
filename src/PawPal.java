import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class PawPal {
    JPanel MainPanel;
    private JTable Kartoteka;
    private JButton DeleteDogButton;
    private JButton AddDogButton;
    private JButton UpdateDogButton;
    private JLabel NumberOfDogsLabel;
    private JButton udomiPsaButton;
    private JLabel NameLabel;
    private JLabel AgeLabel;
    private JLabel BreedLabel;
    private JLabel GenderLabel;
    private JLabel WeightLabel;
    private JLabel SizeLabel;
    private JLabel NotesLabel;
    private JLabel StatusLabel;
    private JLabel ArrivalDateLabel;
    private JPanel ExtraDetailsPanel;
    private JButton exportButton;
    private JLabel Picture;
    private JTextField SearchField;
    DogCRUD dogCRUD = new DogCRUD(); //Pravljenje DogCRUD objekta

    //Konstruktor
    public PawPal() {

        //Ucitavanje podataka iz baze u tabelu
        loadData();

        //Postavljanje prvog redka na odabran radi prikazivanja dodatnih informacija na startu programa
        if (Kartoteka.getRowCount() > 0) {
            Kartoteka.setRowSelectionInterval(0, 0);
            ObjectId id = (ObjectId) Kartoteka.getValueAt(0, 0);
            Dog d = dogCRUD.getDogById(id);
            if (d != null) ShowDetails(d);
        }

        //Listeneri

        AddDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Null se koristi zbog provjere id!=null u addDog metodi
                new AddDog(dogCRUD, PawPal.this, null);
            }
        });

        DeleteDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //Provjera da li je odabran red
                int red = Kartoteka.getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(null, "Odaberite psa iz tabele!");
                    return;
                }

                //Ucitavanje id-a odabranog redka
                String id = Kartoteka.getValueAt(Kartoteka.getSelectedRow(), 0).toString();

                //Kreiranje dialoga za potvrdu brisanja
                int answer = JOptionPane.showConfirmDialog(
                        null,
                        "Jeste li sigurni da želite obrisati psa?",
                        "Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION
                );

                //Provjera odabrane opcije
                if (answer == JOptionPane.YES_OPTION) {
                    if (dogCRUD.deleteDogById(id)) {
                        loadData();
                        ExtraDetailsPanel.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null, "Brisanje nije uspjelo!");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Otkazano brisanje");
                }
            }
        });

        UpdateDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = Kartoteka.getSelectedRow();
                //Provjera da li je odabran red
                if (red == -1) {
                    JOptionPane.showMessageDialog(null, "Odaberite psa iz tabele!");
                    return;
                }

                //Ucitavanje id-a odabranog redka
                ObjectId id = (ObjectId) Kartoteka.getValueAt(red, 0);

                //Kreiranje dialoga za editovanje(sada je id neophodan)
                new AddDog(dogCRUD, PawPal.this, id);

            }
        });
        Kartoteka.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                int red = Kartoteka.getSelectedRow();
                if (red == -1) return;
                ObjectId id = (ObjectId) Kartoteka.getValueAt(red, 0);
                Dog d = dogCRUD.getDogById(id);
                if (d != null) ShowDetails(d);
            }
        });
        udomiPsaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = Kartoteka.getSelectedRow();
                //Provjera da li je odabran red
                if (red == -1) {
                    JOptionPane.showMessageDialog(null, "Odaberite psa iz tabele!");
                    return;
                }

                //Ucitavanje id-a odabranog redka
                ObjectId id = (ObjectId) Kartoteka.getValueAt(red, 0);
                Dog d = dogCRUD.getDogById(id);
                //Udomljenje psa
                d.setAdoptionStatus("Udomljen");
                dogCRUD.updateDog(id,d);
                //Ucitavanje podataka iz baze u tabelu
                ExtraDetailsPanel.setVisible(false);
                loadData();
            }
        });
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toTXTFile( dogCRUD.getAllDogsAsList());
            }
        });
        SearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                TableRowSorter<?> sorter =
                        (TableRowSorter<?>) Kartoteka.getRowSorter();
                sorter.setRowFilter(RowFilter.regexFilter("(?i)"+SearchField.getText(),1));
            }
        });
    }


    public void loadData() {

        //Ucitavanje podataka iz baze u tabelu
        ArrayList<Dog> list = dogCRUD.getAllDogsAsList();

        //Kreiranje modela za tablicu
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            //Isključivanje editovanja
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        //Dodavanje kolona u tabelu
        model.addColumn("ID");
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Spol");
        model.addColumn("Veličina");
        model.addColumn("Status");
        Kartoteka.setModel(model);

        //Dodavanje podataka u tabelu + broj dostupnih pasa
        int dogCount = 0;
        for (Dog d : list) {
            model.addRow(new Object[]{
                    d.getId(),
                    d.getName(),
                    d.getAge(),
                    d.getBreed(),
                    d.getGender(),
                    d.getSize(),
                    d.getAdoptionStatus()
            });
            if (d.getAdoptionStatus().equals("Dostupan")) {
                dogCount++;
            }
        }
        NumberOfDogsLabel.setText("Broj pasa u skloništu: " + list.size() + " | Dostupnih " + dogCount);
    }

    public void ShowDetails(Dog dog) {
        ExtraDetailsPanel.setVisible(true);
        NameLabel.setText("Ime: " + dog.getName());
        AgeLabel.setText("Dob: " + dog.getAge() + " god.");
        BreedLabel.setText("Pasmina: " + dog.getBreed());
        ImageIcon icon ;
        switch (dog.getBreed()) {
            case "Mješanac":
                icon = new ImageIcon("Slike/mixed.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Njemački ovčar":
                icon = new ImageIcon("Slike/german_shepherd.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Zlatni retriver":
                icon = new ImageIcon("Slike/golden.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Beagle":
                icon = new ImageIcon("Slike/beagle.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Haski":
                icon = new ImageIcon("Slike/husky.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Jazavčar":
                icon = new ImageIcon("Slike/dachshund.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;
            case "Francuski buldog":
                icon = new ImageIcon("Slike/french_bulldog.png");
                Picture.setIcon(resizeIcon(icon, 100, 100));
                break;

        }


        GenderLabel.setText("Spol: " + dog.getGender());
        WeightLabel.setText("Težina: " + dog.getWeight() + " kg");
        SizeLabel.setText("Veličina: " + dog.getSize());
        ArrivalDateLabel.setText("Datum dolaska: " + dog.getArrivalDate());
        NotesLabel.setText("Bilješke: " + dog.getNotes());

        String status = dog.getAdoptionStatus();

        StatusLabel.setText("Stanje: " + status);

        if (status.equals("Dostupan")) {
            StatusLabel.setForeground(new Color(22, 163, 74));
        }else if (status.equals("Na liječenju")) {
            StatusLabel.setForeground(new Color(37, 99, 235));
        }
        else {
            StatusLabel.setForeground(new Color(217, 119, 6));
        }

    }

    public void toTXTFile(ArrayList<Dog> list) {
        FileWriter writer = null;
        try {
            writer = new FileWriter("dogs.txt");

            int Adopted=0;
            int UnderTreatment=0;
            int SmallDogs=0;
            int MediumDogs=0;
            int LargeDogs=0;

            for (Dog d1 : list) {

                switch (d1.getAdoptionStatus()) {
                    case "Udomljen":
                        Adopted++;
                        break;
                    case "Na liječenju":
                        UnderTreatment++;
                        break;
                }

                switch (d1.getSize()) {
                    case "Mali":
                        SmallDogs++;
                        break;
                    case "Srednji":
                        MediumDogs++;
                        break;
                    case "Veliki":
                        LargeDogs++;
                        break;
                }
            }

            int InShelter = list.size() - Adopted - UnderTreatment;

            writer.write("Ukupno pasa: " + list.size() + "\n");
            writer.write("U sklonistu "+InShelter+"\n");
            writer.write("Udomljenih pasa: " + Adopted + "\n");
            writer.write("Na liječenju pasa: " + UnderTreatment + "\n");
            writer.write("\nPo veličini\n");
            writer.write("Malih pasa: " + SmallDogs + "\n");
            writer.write("Srednjih pasa: " + MediumDogs + "\n");
            writer.write("Velikih pasa: " + LargeDogs + "\n");
            writer.write("\nExportovano: "+ LocalDateTime.now()+"\n");
            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
        Image image = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH
        );

        return new ImageIcon(image);
    }
}
