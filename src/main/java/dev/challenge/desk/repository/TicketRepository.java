package dev.challenge.desk.repository;

import dev.challenge.desk.domain.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByTeamOrderByCreatedAtDesc(String team);
}
