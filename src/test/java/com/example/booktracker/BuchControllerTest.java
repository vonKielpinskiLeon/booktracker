package com.example.booktracker;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BuchController.class)
class BuchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BuchService service;

    @Test
    void testGetBuecher() throws Exception {
        Buch buch = new Buch("Harry Potter", "J.K. Rowling", 4);
        buch.setId(1L);

        when(service.getAll()).thenReturn(List.of(buch));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Harry Potter")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("J.K. Rowling")));
    }
}


