package dev.challenge.desk;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import dev.challenge.desk.domain.Ticket;
import dev.challenge.desk.service.TicketService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DeskApplicationTests {

    @Autowired
    private TicketService ticketService;

    @Test
    void contextLoads() {}

    @Test
    void createTicketWithNullRequesterDoesNotThrowNPE() {
        // Given
        String subject = "Test Subject";
        // When
        Ticket ticket = ticketService.create(subject, null);
        // Then
        assertNotNull(ticket);
        assertNotNull(ticket.getId());
        assertEquals("priority", ticket.getTeam());
    }

    @Test
    void createTicketWithNullSubjectThrowsIllegalArgumentException() {
        // When
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ticketService.create(null, "requester@example.com");
        });
        // Then
        assertEquals("Subject must not be null or empty", exception.getMessage());
    }

    @Test
    void createTicketWithEmptySubjectThrowsIllegalArgumentException() {
        // When
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ticketService.create("", "requester@example.com");
        });
        // Then
        assertEquals("Subject must not be null or empty", exception.getMessage());
    }

    @Test
    void createTicketWithWhitespaceOnlySubjectThrowsIllegalArgumentException() {
        // When
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ticketService.create("   ", "requester@example.com");
        });
        // Then
        assertEquals("Subject must not be null or empty", exception.getMessage());
    }
}