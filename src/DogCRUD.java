import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class DogCRUD {
    private final MongoCollection<Document> collection;

    //Konstruktor
    public DogCRUD() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("Psi");
    }

    //Pretvaranje iz dokumenta u Dog
    private Dog toDog(Document doc) {
        Dog dog = new Dog(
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
        return dog;
    }

    //Create
    public void addDog(Dog d) {
        //Dodavanje id-a dog-a
        ObjectId newId = new ObjectId();
        d.setId(newId);

        collection.insertOne(d.toDocument());
        String message="Dodan pas sa id-em"+d.getId()+" Ime: "+d.getName()+" ";
        addLog("add",message);
    }

    //Read
    public ArrayList<Dog> getAllDogsAsList() {
        ArrayList<Dog> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();
        while (cursor.hasNext()) {
            list.add(toDog(cursor.next()));
        }
        cursor.close();
        return list;
    }

    public Dog getDogById(ObjectId id) {
        Document doc = collection.find(Filters.eq("_id", id)).first();
        if (doc == null) return null;
        return toDog(doc);
    }

    //Update
    public void updateDog(ObjectId id,Dog d) {
        collection.replaceOne(Filters.eq("_id",id), d.toDocument());
        String message="Uredjen pas sa id-em"+id+" ";
        addLog("edit",message);
    }

    //Delete
    public boolean deleteDogById(String id) {
        ObjectId objectId=new ObjectId(id);
        String message="Obrisan pas sa id-em"+id+" ";
        addLog("delete",message);
        return collection.deleteOne(Filters.eq("_id", objectId))
                .getDeletedCount() > 0;

    }


    //Logovi

    public void addLog(String action, String message){

        try{FileWriter fw=new FileWriter("log.txt", true);
            if(action.equals("add")){
                fw.write(message+" Vrijeme:"+ LocalDateTime.now()+"\n");
            }else if(action.equals("delete")){
                fw.write(message+" Vrijeme:"+LocalDateTime.now()+"\n");
            }else if(action.equals("edit")){
                fw.write(message+" Vrijeme:"+LocalDateTime.now()+"\n");
            }
            fw.close();
        }catch (Exception e){
            System.out.println("Greska prilikom pisanja u log!");
        }
    }


}
