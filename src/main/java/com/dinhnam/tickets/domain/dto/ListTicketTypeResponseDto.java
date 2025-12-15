package com.dinhnam.tickets.domain.dto;

import com.dinhnam.tickets.domain.enums.TicketStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListTicketTypeResponseDto {
    private UUID id;
    private String name;
    private Double price;
}
