package com.cdemaker.rolemodelchatclient.service;

import com.cdemaker.rolemodelchatclient.entity.HelpDeskTicket;
import com.cdemaker.rolemodelchatclient.model.TicketRequest;
import com.cdemaker.rolemodelchatclient.repository.HelpDeskTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HelpDeskTicketService {

    private final HelpDeskTicketRepository helpDeskTicketRepository;


    public HelpDeskTicket createTicket(TicketRequest ticketRequest, String username) {
        HelpDeskTicket openTicket = HelpDeskTicket.builder()
                .issue(ticketRequest.issue())
                .username(username)
                .status("OPEN")
                .createAt(LocalDateTime.now())
                .eta(LocalDateTime.now().plusDays(7))
                .build();
        return helpDeskTicketRepository.save(openTicket);
    }


    public List<HelpDeskTicket> getTicketByUsername(String username) {
        List<HelpDeskTicket> byUsername = helpDeskTicketRepository.findByUsername(username);
        return byUsername;
    }

}
