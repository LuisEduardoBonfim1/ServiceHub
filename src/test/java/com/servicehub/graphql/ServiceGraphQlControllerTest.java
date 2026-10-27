package com.servicehub.graphql;

import com.servicehub.model.dto.response.ServiceResponse;
import com.servicehub.service.ServiceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.graphql.test.tester.GraphQlTester;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;

@GraphQlTest(ServiceGraphQlController.class)
class ServiceGraphQlControllerTest {
    @Autowired GraphQlTester graphQlTester;
    @MockitoBean ServiceService service;

    @Test void returnsServiceFieldsThroughGraphQl() {
        when(service.findAll()).thenReturn(List.of(new ServiceResponse(1L, "Instalação", "Ventilador", new BigDecimal("180.00"), "Elétrica", 3L, true, LocalDateTime.now())));

        graphQlTester.document("{ services { id title category price providerId active } }")
                .execute()
                .path("services[0].title").entity(String.class).isEqualTo("Instalação")
                .path("services[0].providerId").entity(Long.class).isEqualTo(3L);
    }
}
