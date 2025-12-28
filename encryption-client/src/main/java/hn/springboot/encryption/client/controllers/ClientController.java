package hn.springboot.encryption.client.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.springboot.encryption.client.client.SecureProviderClient;
import hn.springboot.encryption.client.dto.PaymentRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {
    private final SecureProviderClient secureProviderClient;

    @PostMapping("/payments")
    public ResponseEntity<String> sendPayment(@RequestBody PaymentRequest request) {
        String response = secureProviderClient.processPayment(request);
        return ResponseEntity.ok(response);
    }
}

