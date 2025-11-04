package MongoDB;

import com.mongodb.client.*;
import org.bson.Document;

public class MongoDBDemo {
    public static void main(String[] args) {

        String url = "mongodb://127.0.0.1:27017";

        MongoClient mongoClient = MongoClients.create(url);

        MongoDatabase database =  mongoClient.getDatabase("Javafs");

        System.out.println("Connected to database :"+database.getName());

        MongoCollection<Document> collection = database.getCollection("Students");

        Document std = new Document("name", "aman")
                .append("age",21)
                .append("dept", "it");

        collection.insertOne(std);


        FindIterable<Document> docs =collection.find(new Document("age",23));
        for(Document d : docs){
            System.out.println(d.toJson());
        }

        System.out.println("-------------------------------------------");

        // 2️⃣ Find all documents
        FindIterable<Document> docss = collection.find();

        // 3️⃣ Print each document
        for (Document doc : docss) {
            System.out.println(doc.toJson());
        }

        //update
        //collection.updateOne(Filters.eq("name", "aman"), Updates.set("age", 23));

        //collection.deleteOne(Filters.eq("name", "aman"));







    }
}
