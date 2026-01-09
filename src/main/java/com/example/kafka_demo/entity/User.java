package com.example.kafka_demo.entity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private Long userId;
    private String firstName;
    private String lastName;
}
