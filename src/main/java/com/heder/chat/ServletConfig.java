package com.heder.chat;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServletConfig {

    @Bean
    ServletRegistrationBean<Servlet> registerChatController() {  
        Servlet servlet = new Servlet();
        ServletRegistrationBean<Servlet> bean = new ServletRegistrationBean<>(servlet, "/api/chat", "/api/messages");
        bean.setLoadOnStartup(1);
        return bean;
    }
}