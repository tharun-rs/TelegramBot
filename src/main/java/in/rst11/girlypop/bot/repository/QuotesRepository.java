package in.rst11.girlypop.bot.repository;

import com.mongodb.client.model.Filters;
import in.rst11.girlypop.bot.dbclient.Mongo;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class QuotesRepository {

    public static String getAll(int limit) {
        StringBuilder sb = new StringBuilder();

        Mongo.quotes()
                .find()
                .limit(limit)
                .forEach(d ->
                        sb.append(d.getString("author"))
                                .append(" (")
                                .append(d.getInteger("year"))
                                .append("): ")
                                .append(d.getString("quote"))
                                .append("\n\n")
                );

        return sb.toString();
    }

    public static void add(String author, int year, String quote) {
        Mongo.quotes().insertOne(
                new Document("author", author)
                        .append("year", year)
                        .append("quote", quote)
        );
    }

    public static List<Integer> getDistinctYears() {
        return Mongo.quotes()
                .distinct("year", Integer.class)
                .into(new ArrayList<>());
    }

    public static List<String> getDistinctAuthors() {
        return Mongo.quotes()
                .distinct("author", String.class)
                .into(new ArrayList<>());
    }

    public static String searchText(String keyword) {
        StringBuilder sb = new StringBuilder();

        Mongo.quotes()
                .find(Filters.regex("quote", keyword, "i"))
                .limit(10)
                .forEach(d ->
                        sb.append(d.getString("author"))
                                .append(" (")
                                .append(d.getInteger("year"))
                                .append("): ")
                                .append(d.getString("quote"))
                                .append("\n\n")
                );

        return sb.toString();
    }

    public static String byYear(int year) {
        StringBuilder sb = new StringBuilder();

        Mongo.quotes()
                .find(Filters.eq("year", year))
                .limit(10)
                .forEach(d ->
                        sb.append(d.getString("author"))
                                .append(": ")
                                .append(d.getString("quote"))
                                .append("\n\n")
                );

        return sb.toString();
    }

    public static String byAuthor(String author) {
        StringBuilder sb = new StringBuilder();

        Mongo.quotes()
                .find(Filters.eq("author", author))
                .limit(10)
                .forEach(d ->
                        sb.append("(")
                                .append(d.getInteger("year"))
                                .append(") ")
                                .append(d.getString("quote"))
                                .append("\n\n")
                );

        return sb.toString();
    }

}

