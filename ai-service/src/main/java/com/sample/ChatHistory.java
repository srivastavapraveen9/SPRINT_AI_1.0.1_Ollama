package com.sample;

import jakarta.persistence.Entity;
import lombok.Data;

import jakarta.persistence.*;

@Data
@Entity
public class ChatHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;

    @Column(length = 5000)
    private String response;
}