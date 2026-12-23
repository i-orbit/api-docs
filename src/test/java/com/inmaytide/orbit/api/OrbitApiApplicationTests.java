package com.inmaytide.orbit.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class OrbitApiApplicationTests {

    /** Verifies the Knife4j entry point and its Springdoc service catalog. */
    @Test
    void exposesAggregatedDocs(@Autowired WebApplicationContext context) throws Exception {
        var mvc = MockMvcBuilders.webAppContextSetup(context).build();
        mvc.perform(get("/doc.html"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("webjars/knife4j/5/")));
        mvc.perform(get("/v3/api-docs/swagger-config"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.urls.length()").value(3))
                .andExpect(jsonPath("$.urls[?(@.name == 'core')].url").value("/core/v3/api-docs"))
                .andExpect(jsonPath("$.urls[?(@.name == 'iam')].url").value("/iam/v3/api-docs"))
                .andExpect(jsonPath("$.urls[?(@.name == 'message')].url").value("/message/v3/api-docs"));
    }
}
