package com.dinhnam.tickets.controllers;

import com.dinhnam.tickets.domain.dto.TicketValidationRequestDto;
import com.dinhnam.tickets.domain.dto.TicketValidationResponseDto;
import com.dinhnam.tickets.domain.entity.TicketValidation;
import com.dinhnam.tickets.domain.enums.TicketValidationMethod;
import com.dinhnam.tickets.mappers.TicketValidationMapper;
import com.dinhnam.tickets.services.TicketValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/ticket-validations")
public class TicketValidationController {

    private final TicketValidationService ticketValidationService;
    private final TicketValidationMapper  ticketValidationMapper;
    // xác thực vé thep phương thức  được gửi từ client qr code hoặc thủ công trả về kq xác thực
    @PostMapping
    public ResponseEntity<TicketValidationResponseDto> validateTicket(
            @RequestBody TicketValidationRequestDto ticketValidationRequestDto
            ){
        TicketValidationMethod method = ticketValidationRequestDto.getMethod();
        TicketValidation ticketValidation;
        if(TicketValidationMethod.MANUAL.equals(method)){
            ticketValidation = ticketValidationService.validateTicketManually(
                    ticketValidationRequestDto.getId()
            );
        } else{
            ticketValidation = ticketValidationService.validateTicketByQrCode(
                    ticketValidationRequestDto.getId()
            );
        }
        return ResponseEntity.ok( ticketValidationMapper.toTicketValidationResponseDto(ticketValidation));
    }
}
