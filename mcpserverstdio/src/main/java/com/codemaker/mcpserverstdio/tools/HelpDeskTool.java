package com.codemaker.mcpserverstdio.tools;

import com.codemaker.mcpserverstdio.entity.HelpDeskTicket;
import com.codemaker.mcpserverstdio.model.TicketRequest;
import com.codemaker.mcpserverstdio.service.HelpDeskTicketService;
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
public class HelpDeskTool {

    private final Logger logger = LoggerFactory.getLogger(HelpDeskTool.class);

    private final HelpDeskTicketService service;

    @Tool(name = "createTicket", description = "Create the support Ticket", returnDirect = true)
    String createTicket(@ToolParam(description = "Details to create a Support ticket")
                        TicketRequest ticketRequest) {
        logger.info("Creating support ticket for user: {} with details: {}", ticketRequest);
        HelpDeskTicket ticket = service.createTicket(ticketRequest);
        logger.info("Ticket created successfully. Ticket ID: {}, Username: {}", ticket.getId(), ticket.getUsername());
        return "Ticket #" + ticket.getId() + "Create successfully for user" + ticket.getUsername();

    }

    @Tool(name = "getTicketStatus", description = "Fetch the status of the tickets base on a given username")
    List<HelpDeskTicket> getTicketStatus(@ToolParam(description =
            "Username to fetch the status of the help tickets") String username) {
        logger.info("Fetching tickets for user: {}", username);
        List<HelpDeskTicket> ticketByUsername = service.getTicketsByUsername(username);
        logger.info("Found {} ticket for user:{}", ticketByUsername.size(), username);
        return ticketByUsername;
    }
}
