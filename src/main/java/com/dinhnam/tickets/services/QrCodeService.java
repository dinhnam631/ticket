package com.dinhnam.tickets.services;

import com.dinhnam.tickets.domain.entity.QrCode;
import com.dinhnam.tickets.domain.entity.Ticket;

import java.util.UUID;

public interface QrCodeService {
    QrCode generateQrCode(Ticket ticket);

    byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}
