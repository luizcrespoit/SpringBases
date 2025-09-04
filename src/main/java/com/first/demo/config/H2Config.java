package com.first.demo.config;//package br.com.prudential.v360.config;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.event.EventListener;
//
//// Enable H2 console due to webflux
//// http://localhost:8099
//@Configuration
//public class H2Config {
//
//    private final String WEB_PORT = "8099";
//    private final String TCP_PORT = "9099";
//    private org.h2.tools.Server webServer;
//    private org.h2.tools.Server tcpServer;
//
//    @EventListener(org.springframework.context.event.ContextRefreshedEvent.class)
//    public void start() throws java.sql.SQLException {
//
//        this.webServer = org.h2.tools.Server.createWebServer("-webPort", WEB_PORT, "-tcpAllowOthers").start();
//        this.tcpServer = org.h2.tools.Server.createTcpServer("-tcpPort", TCP_PORT, "-tcpAllowOthers").start();
//    }
//
//
//
//
//}
