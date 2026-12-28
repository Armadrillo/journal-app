package net.solo.journalApp.Controller;

import net.solo.journalApp.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("journal")
public class JournalEntryController {
    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List <JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @GetMapping("find/{id}")
    public JournalEntry findById(@PathVariable Long id){
        return journalEntries.get(id);
    }

    @PostMapping("{id}")
    public JournalEntry createEntry(@PathVariable Long id, @RequestBody JournalEntry entry){
        journalEntries.put(id, entry);
        return entry;
    }

    @PutMapping("update/{id}")
    public JournalEntry updateEntry(@PathVariable Long id, @RequestBody JournalEntry entry){
        journalEntries.put(id, entry);
        return entry;
    }

    @DeleteMapping("deleteall")
    public boolean deleteAll(){
        journalEntries.clear();
        return true;
    }

    @DeleteMapping("find/{id}")
    public boolean deleteById(@PathVariable Long id){
        return journalEntries.remove(id) != null;
    }
}
