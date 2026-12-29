package com.anaslakim.job_tracker;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class JobApplicationControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllApplications_returns200() throws Exception {
        mockMvc.perform(get("/applications"))
               .andExpect(status().isOk());
    }

    @Test
    void getOneApplication_returnsTheRightCompany() throws Exception {
        mockMvc.perform(get("/applications/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.company").value("Travelers"));
    }

    @Test
    void getApplicationThatDoesNotExist_returns404() throws Exception {
        mockMvc.perform(get("/applications/9999"))
               .andExpect(status().isNotFound());
    }

    @Test
    void addValidApplication_returns201() throws Exception {
        String json = """
            {"company": "CGI", "role": "Software Developer Intern",
             "status": "Applied", "dateApplied": "2026-12-20"}
            """;

        mockMvc.perform(post("/applications")
                   .contentType(MediaType.APPLICATION_JSON)
                   .content(json))
               .andExpect(status().isCreated())
               .andExpect(jsonPath("$.company").value("CGI"));
    }

    @Test
    void addApplicationWithoutCompany_returns400() throws Exception {
        String json = """
            {"role": "Software Developer Intern",
             "status": "Applied", "dateApplied": "2026-12-20"}
            """;

        mockMvc.perform(post("/applications")
                   .contentType(MediaType.APPLICATION_JSON)
                   .content(json))
               .andExpect(status().isBadRequest());
    }

    @Test
    void deleteApplicationThatDoesNotExist_returns404() throws Exception {
        mockMvc.perform(delete("/applications/9999"))
               .andExpect(status().isNotFound());
    }
}