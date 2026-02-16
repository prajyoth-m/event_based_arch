package com.example.login.config;

import java.time.Duration;
import java.util.Arrays;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import com.example.login.entities.User;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthenticationMethod;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.example.login.entities.Client;
import com.example.login.repos.ClientsRepo;
import com.example.login.repos.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableWebSecurity
@Slf4j
public class SecurityConfig {

        @Bean
        @Order(1)
        public SecurityFilterChain authorizationServerSecurityFilterChain(HttpSecurity http) throws Exception {
                OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = new OAuth2AuthorizationServerConfigurer();
                http.securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
                                .with(authorizationServerConfigurer, (authorizationServer) -> authorizationServer
                                                .oidc(Customizer.withDefaults()) // Enable OpenID Connect 1.0
                                );
                http.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/*/login").permitAll()
                                .requestMatchers("/oauth2/default/**").permitAll().anyRequest().authenticated());
                return http.build();
        }

        @Bean
        PasswordEncoder passwordEncoder() {
                return NoOpPasswordEncoder.getInstance();
        }

        @Bean
        UserDetailsManager userDetailsManager(UserRepository userRepository) {
                return new UserDetailsManager() {
                        @Override
                        public void createUser(UserDetails user) {
                                userRepository.save(User.builder().username(user.getUsername())
                                                .password(user.getPassword()).build());
                        }

                        @Override
                        public void updateUser(UserDetails user) {
                                userRepository.save(User.builder().username(user.getUsername())
                                                .password(user.getPassword()).build());
                        }

                        @Override
                        public void deleteUser(String username) {
                                userRepository.delete(User.builder().username(username).build());
                        }

                        @Override
                        public boolean userExists(String username) {
                                return userRepository.findByUsername(username) != null;
                        }

                        @Override
                        public UserDetails loadUserByUsername(String username) {
                                return userRepository.findByUsername(username)
                                                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
                        }

                        @Override
                        public void changePassword(String oldPassword, String newPassword) {
                                String username = SecurityContextHolder.getContext().getAuthentication().getName();
                                User user = userRepository.findByUsername(username)
                                                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
                                if (!passwordEncoder().matches(oldPassword, user.getPassword())) {
                                        throw new BadCredentialsException("Invalid password");
                                }
                                user.setPassword(newPassword);
                                userRepository.save(user);
                        }
                };
        }

        @Bean
        RegisteredClientRepository registeredClientRepository(ClientsRepo clientRepository) {
                return new RegisteredClientRepository() {
                        @Override
                        public void save(RegisteredClient registeredClient) {
                                clientRepository.save(Client.builder()
                                                .id(registeredClient.getId())
                                                .clientId(registeredClient.getClientId())
                                                .clientSecret(registeredClient.getClientSecret())
                                                .authorizationGrantTypes(
                                                                registeredClient.getAuthorizationGrantTypes().stream()
                                                                                .map(AuthorizationGrantType::getValue)
                                                                                .collect(Collectors.joining(",")))
                                                .clientAuthenticationMethods(registeredClient
                                                                .getClientAuthenticationMethods().stream()
                                                                .map(ClientAuthenticationMethod::getValue)
                                                                .collect(Collectors.joining(",")))
                                                .redirectUris(registeredClient.getRedirectUris().stream()
                                                                .collect(Collectors.joining(",")))
                                                .postLogoutRedirectUris(
                                                                registeredClient.getPostLogoutRedirectUris().stream()
                                                                                .collect(Collectors.joining(",")))
                                                .refresh_token_expiry(
                                                                Long.valueOf(
                                                                                registeredClient.getTokenSettings()
                                                                                                .getRefreshTokenTimeToLive()
                                                                                                .toMinutes())
                                                                                .intValue())
                                                .token_expiry(
                                                                Long.valueOf(registeredClient.getTokenSettings()
                                                                                .getAccessTokenTimeToLive().toMinutes())
                                                                                .intValue())
                                                .build());
                        }

                        @Override
                        public RegisteredClient findById(String id) {
                                log.atInfo().log("Finding client by id: " + id);
                                return clientRepository.findById(id).map(client -> {
                                        return RegisteredClient.withId(client.getId()).clientId(client.getClientId())
                                                        .clientSecret(client.getClientSecret())
                                                        .authorizationGrantTypes(grantTypes -> {
                                                                Arrays.stream(client.getAuthorizationGrantTypes()
                                                                                .split(","))
                                                                                .map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .map(AuthorizationGrantType::new)
                                                                                .collect(Collectors.toSet());
                                                        }).clientAuthenticationMethods(authMeths -> {
                                                                Arrays.stream(client.getClientAuthenticationMethods()
                                                                                .split(",")).map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .map(AuthenticationMethod::new)
                                                                                .collect(Collectors.toSet());
                                                        }).redirectUris(redirectUris -> {
                                                                Arrays.stream(client.getRedirectUris().split(","))
                                                                                .map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .collect(Collectors.toSet());
                                                        }).postLogoutRedirectUris(postLogoutRedirectUris -> {
                                                                Arrays.stream(client.getPostLogoutRedirectUris()
                                                                                .split(",")).map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .collect(Collectors.toSet());
                                                        })
                                                        .tokenSettings(TokenSettings.builder()
                                                                        .accessTokenTimeToLive(Duration.ofMinutes(
                                                                                        client.getToken_expiry()))
                                                                        .refreshTokenTimeToLive(Duration.ofMinutes(
                                                                                        client.getRefresh_token_expiry()))
                                                                        .build())
                                                        .build();
                                }).orElse(null);
                        }

                        @Override
                        public RegisteredClient findByClientId(String clientId) {
                                return clientRepository.findByClientId(clientId).map(client -> {
                                        return RegisteredClient.withId(client.getId()).clientId(client.getClientId())
                                                        .clientSecret(client.getClientSecret())
                                                        .authorizationGrantTypes(grantTypes -> {
                                                                Arrays.stream(client.getAuthorizationGrantTypes()
                                                                                .split(","))
                                                                                .map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .map(AuthorizationGrantType::new)
                                                                                .collect(Collectors.toSet());
                                                        }).clientAuthenticationMethods(authMeths -> {
                                                                Arrays.stream(client.getClientAuthenticationMethods()
                                                                                .split(",")).map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .map(AuthenticationMethod::new)
                                                                                .collect(Collectors.toSet());
                                                        }).redirectUris(redirectUris -> {
                                                                Arrays.stream(client.getRedirectUris().split(","))
                                                                                .map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .collect(Collectors.toSet());
                                                        }).postLogoutRedirectUris(postLogoutRedirectUris -> {
                                                                Arrays.stream(client.getPostLogoutRedirectUris()
                                                                                .split(",")).map(String::trim)
                                                                                .filter(s -> !s.isEmpty())
                                                                                .collect(Collectors.toSet());
                                                        })
                                                        .build();
                                }).orElse(null);
                        }
                };
        }

}
