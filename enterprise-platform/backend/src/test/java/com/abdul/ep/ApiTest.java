package com.abdul.ep;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest @AutoConfigureMockMvc
class ApiTest {
  @Autowired MockMvc mvc;
  @Test void needsLogin() throws Exception { mvc.perform(get("/api/enterprises")).andExpect(status().isUnauthorized()); }
  @Test void creates() throws Exception {
    mvc.perform(post("/api/enterprises").with(httpBasic("admin", "change-me")).contentType("application/json")
      .content("{\"name\":\"Acme\",\"industry\":\"IT\",\"employees\":5}")).andExpect(status().isCreated());
  }
  @Test void rejectsBlankName() throws Exception {
    mvc.perform(post("/api/enterprises").with(httpBasic("admin", "change-me")).contentType("application/json")
      .content("{\"name\":\"\",\"industry\":\"IT\"}")).andExpect(status().isBadRequest());
  }
}
