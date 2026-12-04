package dev.challenge.desk.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "tickets")
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String subject;
    @Column(nullable = false) private String requester;
    @Column(nullable = false) private String team;
    @Column(nullable = false) private Instant createdAt;

    protected Ticket() {}
    public Ticket(String subject, String requester, String team) {
        this.subject = subject; this.requester = requester; this.team = team; this.createdAt = Instant.now();
    }
    public Long getId() { return id; }
    public String getSubject() { return subject; }
    public String getRequester() { return requester; }
    public String getTeam() { return team; }
    public Instant getCreatedAt() { return createdAt; }
}
