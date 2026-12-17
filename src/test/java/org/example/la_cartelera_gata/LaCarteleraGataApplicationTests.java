package org.example.la_cartelera_gata;

import org.example.la_cartelera_gata.entity.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LaCarteleraGataApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    @Transactional
    void registrationSavesUserAndShowsSuccessMessage() throws Exception {
        String email = "t" + UUID.randomUUID() + "@x.co";
        String successMessage = "¡Tu cuenta se ha creado correctamente!";

        var result = mockMvc.perform(post("/registro")
                        .param("nombre", "Usuario de prueba")
                        .param("apellidos", "Registro")
                        .param("email", email)
                        .param("password", "Seguro123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/registro"))
                .andExpect(flash().attribute("exito", successMessage))
                .andReturn();

        assertTrue(usuarioRepository.existsByEmail(email));

        mockMvc.perform(get("/registro").flashAttrs(result.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(successMessage)));
    }
}
