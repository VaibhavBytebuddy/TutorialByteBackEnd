package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TutorialInput {

    @NotNull
    private String title;
    @NotNull
    private String description;
    private String category;
    private boolean published;

}
