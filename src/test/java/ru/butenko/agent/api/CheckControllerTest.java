package ru.butenko.agent.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.butenko.agent.model.HttpCheckRequest;
import ru.butenko.agent.model.HttpCheckResult;
import ru.butenko.agent.service.HttpCheckService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CheckController.class)
class CheckControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HttpCheckService httpCheckService;

    @Test
    void checkHttp_shouldReturnCheckResult() throws Exception {
        when(httpCheckService.check(any(HttpCheckRequest.class)))
                .thenReturn(new HttpCheckResult("https://example.com", true, 200, 42, ""));

        mockMvc.perform(post("/api/checks/http")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"https://example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.statusCode").value(200));
    }
}
