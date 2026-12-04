import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PawPal {
    JPanel MainPanel;
    private JTable Kartoteka;
    private JButton DeleteDogButton;
    private JButton AddDogButton;
    private JButton UpdateDogButton;
    DogCRUD dogCRUD = new DogCRUD();

    public PawPal() {
        loadData();
        AddDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddDog(dogCRUD,PawPal.this,null);

            }
        });
        DeleteDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = "";
                try {
                    id = Kartoteka.getValueAt(Kartoteka.getSelectedRow(), 0).toString();
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Niste odabrali nijedan red!");
                    return;
                }

                int answer = JOptionPane.showConfirmDialog(
                        null,
                        "Jeste li sigurni da želite obrisati psa?",
                        "Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer == JOptionPane.YES_OPTION) {
                    if (dogCRUD.deleteDogById(id)) {
                        loadData();
                    }else{
                        JOptionPane.showMessageDialog(null, "Brisanje nije uspjelo!");
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Otkazano brisanje");
                }

            }
        });
        UpdateDogButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = Kartoteka.getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(null, "Odaberite psa iz tabele!");
                    return;
                }

                ObjectId id = (ObjectId) Kartoteka.getValueAt(red, 0);
                new AddDog(dogCRUD, PawPal.this, id);

            }
        });
    }


    public void loadData() {

        ArrayList<Dog> list = dogCRUD.getAllDogsAsList();
        DefaultTableModel model = new DefaultTableModel(){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addColumn("ID");
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Spol");
        model.addColumn("Veličina");
        model.addColumn("Status");
        Kartoteka.setModel(model);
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
        }

    }


}
