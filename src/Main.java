import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog("Muris", 3, "Labrador", "Male", 10, "Small", LocalDate.now(), "Available", "None");
        DogCRUD dogCrud = new DogCRUD();
        dogCrud.addDog(d);
        dogCrud.getAllDogs();

    }
}
