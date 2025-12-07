package in.rst11.girlypop.bot.dbclient;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public final class Mongo {

    private static final MongoClient client =
            MongoClients.create(System.getenv("DB_CONNECTION"));

    private static final MongoDatabase db =
            client.getDatabase("test");

    public static MongoCollection<Document> quotes() {
        return db.getCollection("quotes");
    }
}
