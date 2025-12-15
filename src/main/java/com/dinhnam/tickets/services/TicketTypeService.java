package com.dinhnam.tickets.services;

import com.dinhnam.tickets.domain.entity.Ticket;

import java.util.UUID;

public interface TicketTypeService {

    Ticket purechaseTicket (UUID userId, UUID ticketTypeId);
}
