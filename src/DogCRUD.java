import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.time.LocalDate;
import java.util.ArrayList;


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

    public ArrayList<Dog> getAllDogsAsList() {
        ArrayList<Dog> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();
        while (cursor.hasNext()) {
            Document doc = cursor.next();
            Dog dog= new Dog(
                    doc.getString("name"),
                    doc.getInteger("age"),
                    doc.getString("breed"),
                    doc.getString("gender"),
                    ((Number) doc.get("weight")).doubleValue(),
                    doc.getString("size"),
                    LocalDate.parse(doc.getString("arrivalDate")),
                    doc.getString("adoptionStatus"),
                    doc.getString("notes")
            );
            dog.setId(doc.getObjectId("_id"));
            list.add(dog);
        }
        cursor.close();
        return list;

    }


}
