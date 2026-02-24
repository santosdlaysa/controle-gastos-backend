package com.controle.controlegastosbackend.controller;

import tools.jackson.databind.ObjectMapper;
import com.controle.controlegastosbackend.model.Gasto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class GastoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // Para converter Gasto -> JSON

    @Test
    void deveCriarUmGasto() throws Exception {
        // 1️⃣ Criando objeto gasto
        Gasto gasto = new Gasto();
        gasto.setNome("Aluguel");
        gasto.setCategoria("Moradia");
        gasto.setParcela("1/1");
        gasto.setValor(1500.0);

        // 2️⃣ Convertendo para JSON
        String gastoJson = objectMapper.writeValueAsString(gasto);

        // 3️⃣ Fazendo requisição POST
        mockMvc.perform(post("/gastos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gastoJson))
                .andExpect(status().isCreated()) // espera HTTP 201
                .andExpect(jsonPath("$.nome").value("Aluguel"))
                .andExpect(jsonPath("$.categoria").value("Moradia"))
                .andExpect(jsonPath("$.valor").value(1500.0));
    }
}