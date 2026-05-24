package com.example.restapis.controller;

import com.example.restapis.dto.UserRequestDTO;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/getUserJournal")
public class UserController {

    // storing the journal entries
    List<Object> journal = new ArrayList<>();

    @PostMapping("/addItem")
    public void addItem(@RequestBody UserRequestDTO user) {
        journal.add(user);
    }

    @GetMapping
    public Object getUserJournal() {
        if(!journal.isEmpty()) {
            return journal;
        }

        // creating the response
        Map<String, String> response = new HashMap<>();
        response.put("status", "False");
        response.put("Result", "Journal is empty");

        return response;


        // @PathVariable
     }
}
