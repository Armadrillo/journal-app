package net.solo.journalApp.Controller;

import net.solo.journalApp.Entity.JournalEntry;
import net.solo.journalApp.Service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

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
    public JournalEntry findById(@PathVariable ObjectId id){
        return journalEntryService.findByID(id).orElse(null);
    }

    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry entry){
        entry.setDate(new Date());
        return journalEntryService.saveEntry(entry);
    }

    @PutMapping("update/{id}")
    public JournalEntry updateEntry(@PathVariable ObjectId id, @RequestBody JournalEntry entry){
        return journalEntryService.updateEntry(id, entry);
    }

    @DeleteMapping("deleteall")
    public boolean deleteAll(){
        journalEntryService.deleteAll();
        return true;
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteById(@PathVariable ObjectId id){
        journalEntryService.deleteByID(id);
        return true;
    }
}
