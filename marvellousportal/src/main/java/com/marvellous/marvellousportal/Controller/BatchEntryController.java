package com.marvellous.marvellousportal.Controller;

import com.marvellous.marvellousportal.Entity.BatchEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/batches")
public class BatchEntryController
{
    private HashMap <Long,BatchEntry> batchentries = new HashMap<Long, BatchEntry>();

    //Select * from batches
    @GetMapping
    public ArrayList<BatchEntry> getAll()
    {
        return new ArrayList<>(batchentries.values());
    }

    //insert into batches values(1,"PPA",28000)
    @PostMapping
    public String createEntry(@RequestBody BatchEntry myentry)
    {
        batchentries.put(myentry.getId(),myentry);
        return "Data inserted succesfully";
    }

    @DeleteMapping("/id/{myid}")
    public void deleteEntryById(@PathVariable Long myid)
    {
        batchentries.remove(myid);
    }
 public void updateEntryById(@PathVariable Long myid,@RequestBody BatchEntry myentry)
    {
        batchentries.put(myentry.getId(),myentry);
    }
}
