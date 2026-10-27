package com.servicehub.graphql;

import com.servicehub.model.dto.response.ServiceResponse;
import com.servicehub.service.ServiceService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class ServiceGraphQlController {
    private final ServiceService service;
    public ServiceGraphQlController(ServiceService service) { this.service = service; }
    @QueryMapping public List<ServiceResponse> services() { return service.findAll(); }
    @QueryMapping public ServiceResponse serviceById(@Argument Long id) { return service.findById(id); }
    @QueryMapping public List<ServiceResponse> servicesByProvider(@Argument Long providerId) { return service.findByProviderId(providerId); }
}
