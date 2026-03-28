package com.workflow.backend.controller;

import com.workflow.backend.entity.Ticket;
import com.workflow.backend.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    @GetMapping
    public List<Ticket> getTickets() {
        return ticketService.getAllTickets();
    }
    @RequestMapping("/api/tickets")

        @GetMapping
        public List<Ticket> getAllTickets() {
            return ticketService.getAllTickets();
        }


}