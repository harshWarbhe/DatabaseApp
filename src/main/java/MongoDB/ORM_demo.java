package MongoDB;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

import java.util.logging.Filter;

import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

public class ORM_demo {
    public static void main(String[] args) {

        //pojo Plain old java Object

        //step 1: create registry for Pojo Mapping
        CodecRegistry PojoCodecRegistry = fromRegistries(
                MongoClientSettings.getDefaultCodecRegistry(),
                fromProviders(PojoCodecProvider.builder().automatic(true).build())
        );

        //step 2: Configure MongoDb Client with codex
        MongoClientSettings settings = MongoClientSettings.builder()
                .codecRegistry(PojoCodecRegistry).build();

        //Morphia- ORM library alternate to use

        try(MongoClient mongoClient = MongoClients.create(settings)) {

            //step 3: get database and collection (with pojo class mapping )

            MongoDatabase database = mongoClient.getDatabase("school");
            MongoCollection<Student> students = database.getCollection("students", Student.class);

            Student s1 = new Student("harsh",23, "computer science");
            students.insertOne(s1);
            System.out.println("Inserted student ");

            //step 5: read pojo from mongoDB
            System.out.println("\n All Students");
            for (Student student : students.find()) {
                System.out.println(student);
            }

            //step 6:update a record
            students.updateOne(
                    org.bson.conversions.Bson.class.
                            cast(com.mongodb.client.model.Filters.eq("name", "harsh")),
                    com.mongodb.client.model.Updates.set("course", "revature RRP")
            );
            System.out.println("\nUpdated student");

            //step 7: Delete a record
            students.deleteOne(Filters.eq("name", "harsh"));
            System.out.println("Deleted student ");


        }




    }
}
