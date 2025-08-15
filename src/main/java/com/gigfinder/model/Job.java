package com.gigfinder.model;

import com.gigfinder.model.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name = "jobs", indexes = {
        @Index(name = "idx_jobs_status", columnList = "status")
})
public class Job {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private ClientProfile client;

    @Column(nullable = false, length = 140)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    @ManyToOne 
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne 
    @JoinColumn(name = "sub_category_id")
    private SubCategory subCategory;

    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private JobStatus status = JobStatus.OPEN;

    @Column(name = "location_lat", precision = 9, scale = 6)
    private BigDecimal locationLat;

    @Column(name = "location_lng", precision = 9, scale = 6)
    private BigDecimal locationLng;

    private String address;

    @Column(name = "scheduled_at")
    private OffsetDateTime scheduledAt;

    @Column(name = "created_at")
    @Builder.Default
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
