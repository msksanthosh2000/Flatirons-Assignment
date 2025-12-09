package org.example.interviewScheduling.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false)
    private Interview interview;

    @ManyToOne(optional = false)
    private Interviewer interviewer;

    private String comments;

    private int rating;
}
