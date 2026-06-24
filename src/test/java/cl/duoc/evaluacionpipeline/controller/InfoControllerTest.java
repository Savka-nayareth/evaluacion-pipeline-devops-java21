package cl.duoc.evaluacionpipeline.controller;

import cl.duoc.evaluacionpipeline.config.BuildProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InfoController.class)
@Import(InfoControllerTest.Config.class)
class InfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeEntregarInformacion() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.aplicacion").value("evaluacionpipeline"))
                .andExpect(jsonPath("$.cobertura").value(85.5));
    }

    @TestConfiguration
    static class Config {
        @Bean
        BuildProperties buildProperties() {
            return new BuildProperties(85.5, 42.0);
        }
    }
}
