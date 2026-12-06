
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;


public class MongoDBConnection {
    //Konstante za povezivanje sa MongoDB
    private static MongoClient mongoClient= null;

    //Naziv baze podataka
    private static final String database = "PawPal";

    //Metoda za povezivanje sa bazom podataka
    public static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(System.getenv("MONGO_CONNECTION"));
        }
        return mongoClient.getDatabase(database);
    }


    /* Provjera konekcije(korištena samo za testiranje) potrebno dodati import za dokument
    private static final String CONNECTION_STRING = System.getenv("MONGO_CONNECTION");
    public static MongoDatabase connectTest() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            MongoDatabase database = mongoClient.getDatabase("PawPal");

            // Stvarna provjera komunikacije sa serverom
            database.runCommand(new Document("ping", 1));
            System.out.println("Uspjesno povezivanje na MongoDB!");
            System.out.println("Baza: " + database.getName());
            return database;

        } catch (Exception e) {
            System.out.println("Greska prilikom povezivanja!");
            e.printStackTrace();
            return null;
        }
    }
    public static void disconnect() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            System.out.println("MongoDB konekcija zatvorena.");
        }
    }

     */
}
