package com.staples.bms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "report_schedules")
@Getter @Setter @NoArgsConstructor
public class ReportSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "template_id")
    private ReportTemplate template;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Frequency frequency;

    @Column(length = 10)
    private String runDay;          // MONDAY.. or day of month

    @Column(nullable = false)
    private LocalTime runTime;

    @Column(nullable = false, length = 150)
    private String email;

    private LocalDateTime nextRun;

    @Column(nullable = false)
    private boolean active = true;
}
