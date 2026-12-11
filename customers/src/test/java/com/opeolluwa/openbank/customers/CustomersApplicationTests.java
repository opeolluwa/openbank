package com.opeolluwa.openbank.customers;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class CustomersApplicationTests {

    @Test
    void contextLoads() {
    }

}
