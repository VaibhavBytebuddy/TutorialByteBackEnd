package com.example.demo.service;

import com.example.demo.dto.TutorialInput;
import com.example.demo.dto.TutorialOutput;
import com.example.demo.model.Tutorial;
import com.example.demo.repository.TutorialRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TutorialService {

    private final TutorialRepository tutorialRepository;

    public ResponseEntity<TutorialOutput> createTutorial(TutorialInput tutorialInput) {

        Tutorial tutorial=new Tutorial();
        tutorial.setTitle(tutorialInput.getTitle());
        tutorial.setDescription(tutorialInput.getDescription());
        tutorial.setCategory(tutorialInput.getCategory().toLowerCase());
        tutorial.setPublished(tutorialInput.isPublished());

        Tutorial save = tutorialRepository.save(tutorial);
        TutorialOutput output=new TutorialOutput();

        output.setId(save.getId());
        output.setTitle(save.getTitle());
        output.setDescription(save.getDescription());
        output.setCategory(save.getCategory());
        output.setPublished(save.isPublished());

        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }

    public ResponseEntity<List<Tutorial>> getAllTutorials() {

        List<Tutorial> all = tutorialRepository.findAll();

        return ResponseEntity.status(HttpStatus.OK).body(all);
    }

    public ResponseEntity<TutorialOutput> updateTutorial(String id, @Valid TutorialInput input) {
        Optional<Tutorial> byId = tutorialRepository.findById(id);

        Tutorial tutorial=null;
        if (byId.isPresent())
        {
             tutorial = byId.get();
            tutorial.setTitle(input.getTitle());
            tutorial.setDescription(input.getDescription());
            tutorial.setPublished(input.isPublished());

            tutorialRepository.save(tutorial);

            TutorialOutput output=new TutorialOutput();
            output.setId(id);
            output.setTitle(tutorial.getTitle());
            output.setDescription(tutorial.getDescription());
            output.setPublished(tutorial.isPublished());

            return ResponseEntity.status(HttpStatus.CREATED).body(output);
        }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();




    }

    public ResponseEntity<TutorialOutput> getById(String id) {
        Optional<Tutorial> byId = tutorialRepository.findById(id);
        TutorialOutput output=new TutorialOutput();
        if (byId.isPresent())
        {
            Tutorial tutorial = byId.get();
            output.setId(id);
            output.setTitle(tutorial.getTitle());
            output.setDescription(tutorial.getDescription());
            output.setPublished(tutorial.isPublished());

            return ResponseEntity.status(HttpStatus.FOUND).body(output);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

    }


    public ResponseEntity<Tutorial> deleteById(String id) {
        Optional<Tutorial> byId = tutorialRepository.findById(id);
        if (byId.isPresent())
        {
            Tutorial tutorial = byId.get();
            tutorialRepository.deleteById(id);

            return ResponseEntity.status(HttpStatus.OK).body(tutorial);

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    public ResponseEntity<List<Tutorial>> getPublishedTutorial() {

        List<Tutorial> byPublished = tutorialRepository.findAllByPublished(true);

        if(byPublished.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(byPublished);
    }

    public ResponseEntity<List<Tutorial>> getDraftTutorial() {
        List<Tutorial> byDraft = tutorialRepository.findAllByPublished(false);
        if (byDraft.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(byDraft);

    }


    public ResponseEntity<List<Tutorial>> getByCategory(String category) {
        String lowerCase = category.toLowerCase();
        List<Tutorial> allByCategory = tutorialRepository.findAllByCategory(lowerCase);
        if (allByCategory.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(allByCategory);
    }

    public ResponseEntity<List<Tutorial>> search(String title) {
        List<Tutorial> byTitle = tutorialRepository.findByTitle(title);

        log.debug(String.valueOf(byTitle));
        if (byTitle.isEmpty())
        {
            List<Tutorial> allByCategory = tutorialRepository.findAllByCategory(title);
            log.debug(allByCategory.toString());
            if (allByCategory.isEmpty())
            {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            return ResponseEntity.ok(allByCategory);

        }

        return ResponseEntity.ok(byTitle);
    }
}
