package com.dinhnam.tickets.controllers;

import com.dinhnam.tickets.domain.dto.GetPublishedEventDetailsResponseDto;
import com.dinhnam.tickets.domain.dto.ListPublishedEventResponseDto;
import com.dinhnam.tickets.domain.entity.Event;
import com.dinhnam.tickets.mappers.EventMapper;
import com.dinhnam.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/published-events")
@RequiredArgsConstructor
public class PublishedEventController {

    private final EventService eventService;
    private final EventMapper eventMapper;
    //lấy ds event theo từ khóa  hoặc không, phân trang
    @GetMapping
    public ResponseEntity<Page<ListPublishedEventResponseDto>> listPublishedEvents(
            @RequestParam(required = false) String q,
            Pageable pageable){
        Page<Event> events ;
        if(null != q && !q.trim().isEmpty()){
            events = eventService.searchPublishedEvents(q,pageable);
        } else{
            events = eventService.listPublishedEvents(pageable);
        }

        return ResponseEntity.ok(events
                .map(eventMapper::toListPublishedEventResponseDto));
    }
    //lấy thông tin evet theo eventId
    @GetMapping(path = "/{eventId}")
    public  ResponseEntity<GetPublishedEventDetailsResponseDto> getPublishedEventDetails(
            @PathVariable UUID eventId
    ){
        return eventService.getPublishedEvent(eventId)
                .map(eventMapper::toGetPublishedEventDetailsResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
