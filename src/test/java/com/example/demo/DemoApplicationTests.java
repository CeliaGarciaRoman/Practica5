package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void desinfeccionPuedeConsultarseIniciarseYDetenerse() throws Exception {
		mockMvc.perform(get("/api/base"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(content().json("{\"desinfeccionActiva\":false}"));

		mockMvc.perform(post("/api/base/desinfeccion"))
				.andExpect(status().isOk())
				.andExpect(content().json("{\"desinfeccionActiva\":true}"));

		mockMvc.perform(delete("/api/base/desinfeccion"))
				.andExpect(status().isOk())
				.andExpect(content().json("{\"desinfeccionActiva\":false}"));
	}

}
