package com.gigfinder.model;

import com.gigfinder.model.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name = "reports")
public class Report {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) 
    @JoinColumn(name = "reporter_id")
    private User reporter;

    @ManyToOne(optional = false) 
    @JoinColumn(name = "reported_id")
    private User reported;

    @ManyToOne 
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(columnDefinition = "text", nullable = false)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ReportStatus status = ReportStatus.OPEN;

    @Column(name = "created_at")
    @Builder.Default
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
