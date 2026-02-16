package com.example.login.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "clients")
@Data
@Builder
public class Client {
    @Id
    private String id;
    private String clientId;
    private String clientSecret;
    private String clientAuthenticationMethods;
    private String authorizationGrantTypes;
    private String redirectUris;
    private String postLogoutRedirectUris;
    private String scopes;
    private boolean requireAuthorizationConsent;
    private Integer token_expiry;
    private Integer refresh_token_expiry;
}
