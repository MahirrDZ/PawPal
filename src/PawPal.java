import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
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
    DogCRUD dogCRUD = new DogCRUD(); //Pravljenje DogCRUD objekta

    //Konstruktor
    public PawPal() {
        //Ucitavanje podataka iz baze u tabelu
        loadData();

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
                if (d != null) prikaziDetalje(d);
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

    public void prikaziDetalje(Dog dog) {
        ExtraDetailsPanel.setVisible(true);
        NameLabel.setText("Ime: " + dog.getName());
        AgeLabel.setText("Dob: " + dog.getAge() + " god.");
        BreedLabel.setText("Pasmina: " + dog.getBreed());
        GenderLabel.setText("Spol: " + dog.getGender());
        WeightLabel.setText("Težina: " + dog.getWeight() + " kg");
        SizeLabel.setText("Veličina: " + dog.getSize());
        ArrivalDateLabel.setText("Datum dolaska: " + dog.getArrivalDate());
        NotesLabel.setText("Bilješke: " + dog.getNotes());

        String status = dog.getAdoptionStatus();

        StatusLabel.setText("Stanje: " + status);

        if (status.equals("Dostupan")) {
            StatusLabel.setForeground(new Color(22, 163, 74));
        } else {
            StatusLabel.setForeground(new Color(217, 119, 6));
        }

    }
}
