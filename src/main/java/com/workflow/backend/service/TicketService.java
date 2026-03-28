package com.workflow.backend.service;

import com.workflow.backend.entity.Ticket;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TicketService {

    Ticket createTicket(Ticket ticket);

    List<Ticket> getAllTickets();

}