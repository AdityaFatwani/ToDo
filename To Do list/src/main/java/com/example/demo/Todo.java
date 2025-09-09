package com.example.demo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Todo {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long Id;
   private String task;
   private boolean status;
}

