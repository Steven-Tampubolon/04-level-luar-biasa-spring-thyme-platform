package dev.challenge.desk.service;

import dev.challenge.desk.domain.Ticket;
import dev.challenge.desk.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TicketService {
    private final TicketRepository repository;
    @Value("${desk.assignment.default-team}")
    private String defaultTeam;

    public TicketService(TicketRepository repository) { this.repository = repository; }

    public List<Ticket> all() { return repository.findAll(); }

    @Transactional
    public Ticket create(String subject, String requester) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject must not be null or empty");
        }
        if (requester == null) {
            requester = "vip-user";
        }
        String team = (requester != null && requester.toLowerCase().startsWith("vip-")) ? "priority" : defaultTeam;
        return repository.save(new Ticket(subject, requester, team));
    }
}
