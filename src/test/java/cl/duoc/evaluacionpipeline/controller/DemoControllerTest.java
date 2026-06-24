package cl.duoc.evaluacionpipeline.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DemoController.class)
class DemoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeEjecutarCargaControlada() throws Exception {
        mockMvc.perform(get("/api/demo/carga").param("iteraciones", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.iteraciones").value(10))
                .andExpect(jsonPath("$.estado").value("OK"));
    }

    @Test
    void debeLimitarCargaMaxima() throws Exception {
        mockMvc.perform(get("/api/demo/carga").param("iteraciones", "2000000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.iteraciones").value(1000000));
    }

    @Test
    void debeRegistrarErrorControlado() throws Exception {
        mockMvc.perform(get("/api/demo/error"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500));
    }
}
