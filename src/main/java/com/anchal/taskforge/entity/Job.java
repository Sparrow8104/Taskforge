package com.anchal.taskforge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Setter
@Getter
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String type;

    @Column(nullable = false)
    private String payload;

    @Column(length = 20,nullable = false)
    private String status;

    @Column
    private int attempts;

    @Column
    private Instant runAt;

    @Column
    private Instant createdAt;

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getPayload() {
        return payload;
    }

    public String getStatus() {
        return status;
    }

    public int getAttempts() {
        return attempts;
    }

    public Instant getRunAt() {
        return runAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
