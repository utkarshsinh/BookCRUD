package com.javatechie.book;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:book-list",
        "spring.sql.init.mode=never"
})
@AutoConfigureMockMvc
class BookListTests {

    @Autowired
    private MockMvc mvc;

    @Test
    @Transactional
    @Sql(statements = {
            "INSERT INTO book (title, author) VALUES ('Zinc', 'Author A')",
            "INSERT INTO book (title, author) VALUES ('Amber', 'Author B')"
    })
    void listsBooksInAscendingTitleOrder() throws Exception {
        mvc.perform(get("/book/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].title", contains("Amber", "Zinc")));
    }
}
