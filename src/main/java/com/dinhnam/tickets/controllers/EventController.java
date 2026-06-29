package com.dinhnam.tickets.controllers;

import com.dinhnam.tickets.domain.CreateEventRequest;
import com.dinhnam.tickets.domain.UpdateEventRequest;
import com.dinhnam.tickets.domain.dto.*;
import com.dinhnam.tickets.domain.entity.Event;
import com.dinhnam.tickets.mappers.EventMapper;
import com.dinhnam.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.dinhnam.tickets.util.JwtUtil.parseUserId;

@RestController
@RequestMapping(path =  "/api/v1/events")
//tạo contructor các trường final
@RequiredArgsConstructor
public class EventController {

    private final EventMapper eventMapper;
    private final EventService eventService;
    //tạo evet mới
    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto createEventRequestDto){
        CreateEventRequest createEventRequest = eventMapper.fromDto(createEventRequestDto);
        UUID userId = UUID.fromString(jwt.getSubject());

        Event createdEvent = eventService.createEvent(userId,createEventRequest);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(createdEvent);
        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);
    }
    //update event
    @PutMapping(path = "/{eventId}")
    public ResponseEntity<UpdateEventResponseDto> updateEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId,
            @Valid @RequestBody UpdateEventRequestDto updateEventRequestDto){
        UpdateEventRequest updateEventRequest = eventMapper.fromDto(updateEventRequestDto);
        UUID userId = UUID.fromString(jwt.getSubject());

        Event updatedEvent = eventService.updateEventForOrganizer(userId,eventId,updateEventRequest);

        UpdateEventResponseDto updateEventResponseDto = eventMapper.toUpdateEventResponseDto(updatedEvent);

        return  ResponseEntity.ok(updateEventResponseDto);
    }
    //lấy ds event
    @GetMapping
    public  ResponseEntity<Page<ListEventResponseDto>> listEvents(
            @AuthenticationPrincipal Jwt jwt , Pageable pageable
    ){
        UUID userId = parseUserId(jwt) ;
        Page<Event> events = eventService.listEventsForOrganizer(userId, pageable);
        return  ResponseEntity.ok(events.map(eventMapper::toListEventResponseDto));
    }
    //lấy event tìm thấy hoặc không
    @GetMapping(path = "/{eventId}")
    public ResponseEntity<GetEventDetailsResponseDto> getEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId
    ){
        UUID userId  = parseUserId(jwt);
        return  eventService.getEventForOrganizer(userId, eventId)
                .map(eventMapper::toGetEventDetailsResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    //xóa event
    @DeleteMapping(path = "/{eventId}")
    public ResponseEntity<Void> deleteEvent(
            @AuthenticationPrincipal Jwt jwt,
                    @PathVariable UUID eventId
    ){
        UUID userId = parseUserId(jwt);
        eventService.deleteEventForOrganizer(userId,eventId);
        return ResponseEntity.noContent().build();
    }



}
