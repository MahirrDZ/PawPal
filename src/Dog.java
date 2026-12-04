import java.time.LocalDate;
import org.bson.Document;
import org.bson.types.ObjectId;

public class Dog {
    private ObjectId id;
    private String name;
    private int age;
    private String breed;
    private String gender;
    private double weight;
    private String size;
    private LocalDate arrivalDate;
    private String adoptionStatus;
    private String notes; //Dodatne napomene

    //Konstruktor
    public Dog(String name, int age, String breed, String gender, double weight, String size, LocalDate arrivalDate, String adoptionStatus, String notes) {

        this.name = name;
        this.age = age;
        this.breed = breed;
        this.gender = gender;
        this.weight = weight;
        this.size = size;
        this.arrivalDate = arrivalDate;
        this.adoptionStatus = adoptionStatus;
        this.notes = notes;

    }

    //Setteri
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
    public void setId(ObjectId id) { this.id = id; }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public void setArrivalDate(LocalDate arrivalDate) {
        this.arrivalDate = arrivalDate;
    }
    public void setAdoptionStatus(String adoptionStatus) {
        this.adoptionStatus = adoptionStatus;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    //Getteri
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getBreed(){
        return breed;
    }
    public String getGender() {
        return gender;
    }
    public double getWeight() {
        return weight;
    }
    public String getSize() {
        return size;
    }
    public ObjectId getId() { return id; }
    public LocalDate getArrivalDate() {
        return arrivalDate;
    }
    public String getAdoptionStatus() {
        return adoptionStatus;
    }
    public String getNotes() {
        return notes;
    }

    //Metoda za konverziju u Document
    public Document toDocument() {
        Document document=new Document("name", name)
                .append("age", age)
                .append("breed", breed)
                .append("gender", gender)
                .append("weight", weight)
                .append("size", size)
                .append("arrivalDate", arrivalDate != null ? arrivalDate.toString() : null)
                .append("adoptionStatus", adoptionStatus)
                .append("notes", notes);
        if (id != null) {
            document.append("_id", id);
        }
        return document;
    }
}
