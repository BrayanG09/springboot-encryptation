package hn.springboot.encryption.server.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import hn.springboot.encryption.server.crypto.JweDecryptService;
import hn.springboot.encryption.server.crypto.JwsVerifyService;
import hn.springboot.encryption.server.utils.ByteArrayServletInputStream;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DecryptionFilter extends OncePerRequestFilter {
    private final JweDecryptService jweDecryptService;
    private final JwsVerifyService jwsVerifyService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String encryptedBody = request.getReader()
                    .lines()
                    .collect(Collectors.joining());

            // (1) Desencriptar el cuerpo JWE con la clave privada
            String signed = jweDecryptService.decrypt(encryptedBody);

            // (2) Verificar la firma JWS con la clave pública del remitente
            String payload = jwsVerifyService.verify(signed);

            byte[] payloadBytes =
                    payload.getBytes(StandardCharsets.UTF_8);

            // (3) Envolver la solicitud original para proporcionar el cuerpo desencriptado
            HttpServletRequest wrapped =
                    new HttpServletRequestWrapper(request) {

                        @Override
                        public ServletInputStream getInputStream() {
                            return new ByteArrayServletInputStream(payloadBytes);
                        }

                        @Override
                        public BufferedReader getReader() {
                            return new BufferedReader(
                                    new InputStreamReader(getInputStream())
                            );
                        }
                    };

            filterChain.doFilter(wrapped, response);

        } catch (Exception e) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
        }
    }
}

