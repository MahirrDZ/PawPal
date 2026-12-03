import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;


public class DogCRUD {
    private final MongoCollection<Document> collection;

    public DogCRUD() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("Psi");
    }

    //Create
    public void addDog(Dog d) {
        collection.insertOne(d.toDocument());
    }

    //Read
    public void getAllDogs() {
        MongoCursor<Document> cursor = collection.find().iterator();
        while (cursor.hasNext()) {
            Document dog = cursor.next();
            System.out.println(dog.toJson());
        }
    }

}
