package com.example.UberProject_EntityService.models;

import jakarta.persistence.Entity;
import lombok.*;

import java.util.Random;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Otp extends BaseModel{

    private String code;

    private String SentToNumber;

    public static Otp make(String phoneNumber){
        Random rand = new Random();

        Integer code =1000+ rand.nextInt(9000);

        return Otp.builder().code(code.toString()).SentToNumber(phoneNumber).build();

    }
}
