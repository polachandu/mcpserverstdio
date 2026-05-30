package com.example.mcpserverstdio.tools;

import com.example.mcpserverstdio.TicketRequest;
import com.example.mcpserverstdio.entity.HelpDeskTicket;
import com.example.mcpserverstdio.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Component
public class HelpDeskTools {

    private final HelpDeskTicketService helpDeskTicketService;

    @Tool(name="createTicket", description = "Create the support ticket")
    String createTicket(@ToolParam(description="Details to support the ticket")TicketRequest ticketRequest){
    log.info("Creating support ticket for user: {} with details: {}", ticketRequest);
        HelpDeskTicket savedTicket = helpDeskTicketService.createTicket(ticketRequest);
        log.info("Ticket created successfully. Ticket ID: {}, Username: {}", savedTicket.getId());
        return "Ticket id: "+savedTicket.getId()+" created successfully for user "+savedTicket.getUsername();
    }

    @Tool(name="getTicketStatus", description = "Fetch the status of the tickets based on a given username")
    List<HelpDeskTicket> getTicketStatus(@ToolParam(description = "Username to fetch the status of the help desk tickets") String username){
        log.info("Fetching tickets for user: {}", username);
        List<HelpDeskTicket> tickets = helpDeskTicketService.getTicketsByUsername(username);
        log.info("Found {} tickets for user: {}",tickets.size(), username);
        return tickets;
    }
}
