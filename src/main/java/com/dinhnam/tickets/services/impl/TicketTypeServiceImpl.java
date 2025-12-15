package com.dinhnam.tickets.services.impl;

import com.dinhnam.tickets.domain.entity.Ticket;
import com.dinhnam.tickets.domain.entity.TicketType;
import com.dinhnam.tickets.domain.entity.User;
import com.dinhnam.tickets.domain.enums.TicketStatusEnum;
import com.dinhnam.tickets.exceptions.TicketTypeNotFoundException;
import com.dinhnam.tickets.exceptions.TicketsSoldOutException;
import com.dinhnam.tickets.exceptions.UserNotFoundException;
import com.dinhnam.tickets.repositories.TicketRepository;
import com.dinhnam.tickets.repositories.TicketTypeRepository;
import com.dinhnam.tickets.repositories.UserRepository;
import com.dinhnam.tickets.services.QrCodeService;
import com.dinhnam.tickets.services.TicketTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
@Service
@RequiredArgsConstructor
public class TicketTypeServiceImpl implements TicketTypeService {

    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final QrCodeService qrCodeService;

    @Override
    @Transactional
    public Ticket purechaseTicket(UUID userId, UUID ticketTypeId) {
        User user =userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(
                String.format("User with ID '%s' was not found", userId)
        ));
        TicketType ticketType = ticketTypeRepository.findByIdWithLock(ticketTypeId)
                .orElseThrow(()-> new TicketTypeNotFoundException(
                String.format("Ticket type with ID '%s' was not found",ticketTypeId)
        ));
        int purchasedTickets = ticketRepository.countByTicketTypeId(ticketType.getId());
        Integer totalAvailable = ticketType.getTotalAvailable();

        if(purchasedTickets + 1> totalAvailable ){
            throw  new TicketsSoldOutException();
        }
        Ticket ticket = new Ticket();
        ticket.setStatus(TicketStatusEnum.PURCHASED);
        ticket.setTicketType(ticketType);
        ticket.setPurchaser(user);

        Ticket savedTicket = ticketRepository.save(ticket);
        qrCodeService.generateQrCode(savedTicket);

        return ticketRepository.save(savedTicket);
    }
}
