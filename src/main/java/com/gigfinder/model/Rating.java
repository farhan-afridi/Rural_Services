package com.gigfinder.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name = "ratings")
public class Rating {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) 
    @JoinColumn(name = "job_id")
    private Job job;

    @ManyToOne(optional = false) 
    @JoinColumn(name = "reviewer_id")
    private User reviewer;

    @ManyToOne(optional = false) 
    @JoinColumn(name = "reviewee_id")
    private User reviewee;

    @Column(nullable = false)
    private Integer score; // 1..5

    @Column(columnDefinition = "text")
    private String comment;

    @Column(name = "created_at")
    @Builder.Default
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
