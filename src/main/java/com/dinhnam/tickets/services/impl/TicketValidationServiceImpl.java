package com.dinhnam.tickets.services.impl;

import com.dinhnam.tickets.domain.entity.QrCode;
import com.dinhnam.tickets.domain.entity.Ticket;
import com.dinhnam.tickets.domain.entity.TicketValidation;
import com.dinhnam.tickets.domain.enums.QrCodeStatusEnum;
import com.dinhnam.tickets.domain.enums.TicketValidationMethod;
import com.dinhnam.tickets.domain.enums.TicketValidationStatusEnum;
import com.dinhnam.tickets.exceptions.QrCodeNotFoundException;
import com.dinhnam.tickets.exceptions.TicketNotFoundException;
import com.dinhnam.tickets.repositories.QrCodeRepository;
import com.dinhnam.tickets.repositories.TicketRepository;
import com.dinhnam.tickets.repositories.TicketValidationRepository;
import com.dinhnam.tickets.services.TicketValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketValidationServiceImpl implements TicketValidationService {

    private final QrCodeRepository qrCodeRepository;
    private final TicketValidationRepository ticketValidationRepository;
    private final TicketRepository ticketRepository;
    @Override
    public TicketValidation validateTicketByQrCode(UUID qrCodeId) {
        QrCode qrCode = qrCodeRepository.findByIdAndStatus(qrCodeId, QrCodeStatusEnum.ACTIVE)
                .orElseThrow(()-> new QrCodeNotFoundException(
                        String.format(
                                "QR Code with ID %s was not found", qrCodeId
                        )
                ));
        Ticket ticket =qrCode.getTicket();

        return validateTicket(ticket);
    }

    private TicketValidation validateTicket(Ticket ticket) {
        TicketValidation ticketValidation  = new TicketValidation();
        ticketValidation.setTicket(ticket);
        ticketValidation.setValidationMethod(TicketValidationMethod.QR_SCAN);

        TicketValidationStatusEnum ticketValidationStatus = ticket.getValidations().stream()
                .filter(v -> TicketValidationStatusEnum.VALID.equals(v.getStatus()))
                .findFirst()
                .map(v -> TicketValidationStatusEnum.INVALID)
                .orElse(TicketValidationStatusEnum.VALID);

        ticketValidation.setStatus(ticketValidationStatus);
        return ticketValidationRepository.save(ticketValidation);
    }

    @Override
    public TicketValidation validateTicketManually(UUID ticketId) {
        Ticket ticket =  ticketRepository.findById(ticketId).orElseThrow(
                TicketNotFoundException::new
        );
        return validateTicket(ticket);
    }
}
