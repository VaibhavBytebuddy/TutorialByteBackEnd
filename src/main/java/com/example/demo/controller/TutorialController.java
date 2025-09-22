package com.example.demo.controller;


import com.example.demo.dto.TutorialInput;
import com.example.demo.dto.TutorialOutput;
import com.example.demo.model.Tutorial;
import com.example.demo.service.TutorialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutorial")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:4200")
public class TutorialController {

    private final TutorialService tutorialService;

    @PostMapping
    public ResponseEntity<TutorialOutput> createTutorial( @Valid  @RequestBody TutorialInput tutorialInput)
    {
        return tutorialService.createTutorial(tutorialInput);
    }

    @GetMapping
    public ResponseEntity<List<Tutorial>> getTutorials()
    {
        return tutorialService.getAllTutorials();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TutorialOutput> updateTutorial(@PathVariable String id,@Valid @RequestBody TutorialInput input)
    {
        return tutorialService.updateTutorial(id,input);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TutorialOutput> getById(@PathVariable String id)
    {
        return tutorialService.getById(id);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Tutorial> deleteById(@PathVariable String id)
    {
        return tutorialService.deleteById(id);
    }


}
