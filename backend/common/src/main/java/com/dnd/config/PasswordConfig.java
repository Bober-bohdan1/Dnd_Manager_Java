package com.dnd.config;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class PasswordConfig {

    private Argon2 argon2;

    @Bean
    public static Argon2 argon2() {
        return Argon2Factory.create();
    }

    public String hash_password(String pass){
        return argon2.hash(2, 65536, 1, pass);
    }

    public boolean verify(String hash_pass , String pass){
        return argon2.verify(hash_pass,pass);
    }
}
