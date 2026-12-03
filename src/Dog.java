public class Dog {
    private String name;
    private int age;
    private String breed;

    //Konstruktor
    public Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    //Setteri

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setBreed(String breed){
        this.breed=breed;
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

    // Metoda za ispis detalja o psu
    public void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Breed: " + breed);
    }
}
