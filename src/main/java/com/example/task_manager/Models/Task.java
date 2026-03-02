package com.example.task_manager.Models;

import jakarta.persistence.*;
import lombok.*;


// lombok
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

// sql
@Entity
@Table(name = "user_tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "is_complete")
    private Boolean isComplete;

}
