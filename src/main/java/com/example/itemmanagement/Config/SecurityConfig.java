package com.example.itemmanagement.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration // it tells to spring that this class is responsible for configuration instructions, and it processes when it's setting up the application
public class SecurityConfig {
    //Here we are securing the Http requests through the security Filter chain object and configuring all the rules inside this method through this(SecurityFilterChain object)
    //before it reaches to controller, it checks all the rules which we define here
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
                .csrf(csrf -> csrf.ignoringRequestMatchers("/auth/register", "/auth/login", "/auth/refresh", "/auth/logout"))
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt ->jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())))
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/register", "/auth/login", "/auth/refresh", "/auth/logout").permitAll()
                        .requestMatchers(HttpMethod.POST, "/items").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/showItems", "/item/**", "/items").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/items/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/items/**").hasRole("ADMIN")
                .anyRequest().authenticated());
        return httpSecurity.build(); // httpSecurity.build() - builds the configured Security filter chain
    }

    @Bean
    //since the password never store the direct value, we should use this method to convert the password into secure hash (Hashing(Password)) before save in the database
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){
        return configuration.getAuthenticationManager();
    }

    //Configure spring security to read the role claim from the JWT token and convert into an authority like ROLE_USER
    public JwtAuthenticationConverter jwtAuthenticationConverter(){
        JwtGrantedAuthoritiesConverter jwtAuthConverter = new JwtGrantedAuthoritiesConverter(); // we need this class to convert the USER role into ROLE_USER(an authority)
        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter(); // uses the authorities converter to obtain the user's authorities and then helps create the users authentication info
        jwtAuthConverter.setAuthoritiesClaimName("role");// we have created the JwtGrantedAuthoritiesConverter object, to configure which claim to read (role)
        jwtAuthConverter.setAuthorityPrefix("ROLE_");// and which prefix to add (ROLE_)---which means we are changing the default configuration which spring security provides
        jwtConverter.setJwtGrantedAuthoritiesConverter(jwtAuthConverter);
        return jwtConverter; // the returned object is jwtConverter
        // since JwtAuthenticationConverter is the return type, this method must return an object of type JwtAuthenticationConverter
    }
}
