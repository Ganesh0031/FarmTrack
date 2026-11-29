package com.example.framtrack.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;

@Configuration
public class ConfigClass {
    private static  final SecureRandom random=new SecureRandom();
    @Bean
    public ModelMapper ModelMapper(){
        return new ModelMapper();
    }
    public static String generateOtp(){
        int otp=100000+random.nextInt();
        return String.valueOf(otp);
    }


}
