package hn.springboot.encryption.client.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import hn.springboot.encryption.client.dto.PaymentRequest;

@Service
public class SecureProviderClient {
        private final RestTemplate restTemplate;
        private final String providerBaseUrl;

        public SecureProviderClient(
                        RestTemplate restTemplate,
                        @Value("${provider.base-url}") String providerBaseUrl
                ) {
                this.restTemplate = restTemplate;
                this.providerBaseUrl = providerBaseUrl;
        }

        public String processPayment(PaymentRequest request) {

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                HttpEntity<PaymentRequest> entity = new HttpEntity<>(request, headers);

                ResponseEntity<String> response = restTemplate.exchange(
                                providerBaseUrl + "/secure/process",
                                HttpMethod.POST,
                                entity,
                                String.class);

                return response.getBody();
        }
}
