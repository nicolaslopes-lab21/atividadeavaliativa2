package com.example.atividadeavaliativa2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

public class Welcome {
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> welcome() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of(
                        "mensagem", "Bem-vindo à API REST de Nicolas DE Souza Silva Lopes"
                ));
    }
}

