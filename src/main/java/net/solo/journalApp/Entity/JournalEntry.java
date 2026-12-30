package net.solo.journalApp.Entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@JsonPropertyOrder({"id", "title", "content", "date"})
@Document(collection = "journal_entries")
@Data
public class JournalEntry {
    @Id
    private ObjectId id;

    private String title;

    private String content;

    private Date date;
}
