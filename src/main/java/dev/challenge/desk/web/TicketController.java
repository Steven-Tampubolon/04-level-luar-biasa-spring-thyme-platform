package dev.challenge.desk.web;

import dev.challenge.desk.service.TicketService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {
    private final TicketService service;
    public TicketController(TicketService service) { this.service = service; }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tickets", service.all());
        model.addAttribute("form", new TicketForm("", ""));
        return "index";
    }

    @PostMapping("/tickets")
    public String create(@Valid @ModelAttribute("form") TicketForm form, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tickets", service.all());
            return "index";
        }
        service.create(form.subject(), form.requester());
        return "redirect:/";
    }

    public record TicketForm(@NotBlank String subject, @NotBlank String requester) {}
}
