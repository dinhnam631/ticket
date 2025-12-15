package com.dinhnam.tickets.mappers;

import com.dinhnam.tickets.domain.dto.TicketValidationResponseDto;
import com.dinhnam.tickets.domain.entity.TicketValidation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface TicketValidationMapper {

    @Mapping(target = "ticketId", source =  "ticket.id")
    TicketValidationResponseDto toTicketValidationResponseDto(TicketValidation ticketValidation);
}
