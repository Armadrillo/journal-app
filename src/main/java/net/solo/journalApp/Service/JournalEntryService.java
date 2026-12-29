package net.solo.journalApp.Service;

import net.solo.journalApp.Entity.JournalEntry;
import net.solo.journalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public List<JournalEntry> getAllEntries(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findByID(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public JournalEntry saveEntry(JournalEntry journalEntry){
        journalEntry.setDate(new Date());
        return journalEntryRepository.save(journalEntry);
    }

    public JournalEntry updateEntry(ObjectId id, JournalEntry newEntry){
        Optional<JournalEntry> oldEntry = findByID(id);
        if(oldEntry.isPresent()){
            if(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty()) oldEntry.get().setTitle(newEntry.getTitle());
            if(newEntry.getContent() != null && !newEntry.getContent().isEmpty()) oldEntry.get().setContent(newEntry.getContent());
            return journalEntryRepository.save(oldEntry.get());
        }
        return null;
    }

    public boolean deleteByID(ObjectId id){
        journalEntryRepository.deleteById(id);
        return true;
    }

    public boolean deleteAll(){
        journalEntryRepository.deleteAll();
        return true;
    }
}
//controller => service => repository