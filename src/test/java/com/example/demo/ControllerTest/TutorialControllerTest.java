package com.example.demo.ControllerTest;

import com.example.demo.dto.TutorialInput;
import com.example.demo.dto.TutorialOutput;
import com.example.demo.controller.TutorialController;
import com.example.demo.service.TutorialService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TutorialController.class)
public class TutorialControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TutorialService tutorialService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateTutorial() throws Exception
    {
        TutorialInput input=new TutorialInput();
        input.setTitle("Spring boot Testing");
        input.setDescription("Testing my create controller method");
        input.setPublished(true);

        //
        TutorialOutput output=new TutorialOutput();
        output.setId("1");
        output.setTitle("Spring boot Testing");
        output.setDescription("Testing my create controller method");
        output.setPublished(true);

        when(tutorialService.createTutorial(input))
                .thenReturn(ResponseEntity.status(201).body(output));

        mockMvc.perform(post("/api/tutorial")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("Spring boot Testing"))
                .andExpect(jsonPath("$.description").value("Testing my create controller method"))
                .andExpect(jsonPath("$.published").value(true));
    }




}
