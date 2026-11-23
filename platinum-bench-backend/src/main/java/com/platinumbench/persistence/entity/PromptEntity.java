package com.platinumbench.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "prompt") 
@Entity 
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 

public class PromptEntity {
    @Id 
    @Column(name = "prompt_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "prompt_text", columnDefinition = "text")
    private String promptText;

    @Column(name = "expected_answer", columnDefinition = "text")
    private String expectedAnswer;
}
