import java.time.LocalDate;

public class Dog {
    private int id;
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
    public Dog(int id, String name, int age, String breed, String gender, double weight, String size, LocalDate arrivalDate, String adoptionStatus, String notes) {
        this.id = id;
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
    public void setId(int id) {
        this.id = id;
    }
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
    public int getId() {
        return id;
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
    public LocalDate getArrivalDate() {
        return arrivalDate;
    }
    public String getAdoptionStatus() {
        return adoptionStatus;
    }
    public String getNotes() {
        return notes;
    }

    // Metoda za ispis detalja o psu
    public void printDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Breed: " + breed);
        System.out.println("Gender: " + gender);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Size: " + size);
        System.out.println("Arrival Date: " + arrivalDate);
        System.out.println("Adoption Status: " + adoptionStatus);
        System.out.println("Notes: " + notes);
    }
}
