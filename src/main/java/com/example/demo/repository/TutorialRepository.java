package com.example.demo.repository;

import com.example.demo.model.Tutorial;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TutorialRepository extends MongoRepository<Tutorial,String> {

    public List<Tutorial> findAllByPublished(boolean published);
    public List<Tutorial> findAllByCategory(String category);

    public List<Tutorial> findByTitle(String title);

}
