import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class PawPal {
    JPanel MainPanel;
    private JTable Kartoteka;
    private JButton button1;
    private JButton upišiPsaButton;
    DogCRUD dogCRUD = new DogCRUD();

    public PawPal() {
        loadData();
    }


    private void loadData() {

        ArrayList<Dog> list = dogCRUD.getAllDogsAsList();
        DefaultTableModel model = new DefaultTableModel();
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
