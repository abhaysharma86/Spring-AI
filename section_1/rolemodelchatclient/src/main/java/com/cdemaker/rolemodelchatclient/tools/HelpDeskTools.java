package com.cdemaker.rolemodelchatclient.tools;

import com.cdemaker.rolemodelchatclient.entity.HelpDeskTicket;
import com.cdemaker.rolemodelchatclient.model.TicketRequest;
import com.cdemaker.rolemodelchatclient.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HelpDeskTools {

    private final Logger logger = LoggerFactory.getLogger(HelpDeskTools.class);

    private final HelpDeskTicketService service;

    @Tool(name = "createTicket", description = "Create the support Ticket", returnDirect = true)
    String createTicket(@ToolParam(description = "Details to create a Support ticket")
                        TicketRequest ticketRequest,
                        ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        logger.info("Creating support ticket for user: {} with details: {}", username, ticketRequest);
        HelpDeskTicket ticket = service.createTicket(ticketRequest, username);
        logger.info("Ticket created successfully. Ticket ID: {}, Username: {}", ticket.getId(), ticket.getUsername());
        return "Ticket #" + ticket.getId() + "Create successfully for user" + ticket.getUsername();

    }

    @Tool(description = "Fetch the status of the tickets base on a given username")
    List<HelpDeskTicket> getTicketStatus(ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        logger.info("Fetching tickets for user: {}", username);
        List<HelpDeskTicket> ticketByUsername = service.getTicketByUsername(username);
        logger.info("Found {} ticket for user:{}", ticketByUsername.size(), username);
        return ticketByUsername;
    }

}
