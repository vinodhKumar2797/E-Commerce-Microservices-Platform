package com.acme.ecommerce.auth;

import static org.assertj.core.api.Assertions.assertThat;

import com.acme.ecommerce.auth.web.dto.AuthDtos.LoginRequest;
import com.acme.ecommerce.auth.web.dto.AuthDtos.RegisterRequest;
import com.acme.ecommerce.auth.web.dto.AuthDtos.TokenResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AuthControllerTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    void register_login_refresh_flow() {
        var reg = new RegisterRequest("user@example.com", "s3cret", "USER");
        var regResp = rest.postForEntity("/auth/register", reg, Void.class);
        assertThat(regResp.getStatusCode()).isEqualTo(HttpStatus.OK);

        var login = new LoginRequest("user@example.com", "s3cret");
        ResponseEntity<TokenResponse> loginResp = rest.postForEntity("/auth/login", login, TokenResponse.class);
        assertThat(loginResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(loginResp.getBody()).isNotNull();
        String refresh = loginResp.getBody().refreshToken();

        ResponseEntity<TokenResponse> refResp = rest.postForEntity("/auth/refresh", java.util.Map.of("refreshToken", refresh), TokenResponse.class);
        assertThat(refResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(refResp.getBody()).isNotNull();
        assertThat(refResp.getBody().accessToken()).isNotBlank();
    }
}


