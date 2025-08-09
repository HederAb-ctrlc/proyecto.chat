package com.heder.chat;

import jakarta.servlet.http.*;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;

public class Servlet extends HttpServlet {

    private Message chatService;

    @Override
    public void init() {
        var context = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
        this.chatService = context.getBean(Message.class);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String userMessage = request.getParameter("message");
        String finalResponse = userMessage ;

        chatService.addMessage(finalResponse);
       MessageHandler.broadcast("new", finalResponse);

        response.setContentType("text/plain");
        response.getWriter().print(finalResponse);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String message = request.getParameter("message");
        chatService.removeMessage(message);
        MessageHandler.broadcast("delete", message);

        response.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.getWriter().print("[\"" + String.join("\",\"", chatService.getMessages()) + "\"]");
    }
}