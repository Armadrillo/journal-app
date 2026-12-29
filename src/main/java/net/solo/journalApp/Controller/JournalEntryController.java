package net.solo.journalApp.Controller;

import net.solo.journalApp.Entity.JournalEntry;
import net.solo.journalApp.Service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("journal")
public class JournalEntryController {
    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List <JournalEntry> getAllEntries(){
        return journalEntryService.getAllEntries();
    }

    @GetMapping("find/{id}")
    public ResponseEntity<JournalEntry> findById(@PathVariable ObjectId id){
        Optional<JournalEntry> journalEntry = journalEntryService.findByID(id);
        return journalEntry
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry entry){
        return new ResponseEntity<>(journalEntryService.saveEntry(entry), HttpStatus.CREATED);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<JournalEntry> updateEntry(@PathVariable ObjectId id, @RequestBody JournalEntry entry){
        JournalEntry journalEntry = journalEntryService.updateEntry(id, entry);
        if(journalEntry == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(journalEntry, HttpStatus.OK);
    }

    @DeleteMapping("deleteall")
    public ResponseEntity<?> deleteAll(){
        journalEntryService.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId id){
        journalEntryService.deleteByID(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
