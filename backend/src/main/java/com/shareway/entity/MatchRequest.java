package com.shareway.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "match_requests")
public class MatchRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "from_commute_id", nullable = false)
    private Commute fromCommute;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "to_commute_id", nullable = false)
    private Commute toCommute;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status = RequestStatus.PENDING;

    private LocalDateTime createdAt = LocalDateTime.now();

    public MatchRequest() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Commute getFromCommute() {
        return fromCommute;
    }

    public void setFromCommute(Commute fromCommute) {
        this.fromCommute = fromCommute;
    }

    public Commute getToCommute() {
        return toCommute;
    }

    public void setToCommute(Commute toCommute) {
        this.toCommute = toCommute;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
