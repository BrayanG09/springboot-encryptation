package hn.springboot.encryption.server.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secure")
public class PaymentController {

    @PostMapping("/process")
    public ResponseEntity<String> process(@RequestBody String payload) {
        return ResponseEntity.ok("Procesado: " + payload);
    }
}

