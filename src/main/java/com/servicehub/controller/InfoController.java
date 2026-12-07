package com.servicehub.controller;
import com.servicehub.model.dto.response.InfoResponse; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/info") public class InfoController { @GetMapping public InfoResponse info(){return new InfoResponse("OK","1.0.0","ServiceHub API disponível");} }
