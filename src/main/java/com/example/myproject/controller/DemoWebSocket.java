//package com.example.myproject.controller;
//
//import org.springframework.stereotype.Component;
//
//import javax.websocket.*;
//import javax.websocket.server.PathParam;
//import javax.websocket.server.ServerEndpoint;
//import java.io.IOException;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@ServerEndpoint("/ws/{roomId}")
//@Component
//public class DemoWebSocket {
//
//    // 存储所有在线会话
//    private static Map<String, Session> sessions = new ConcurrentHashMap<>();
//
//    @OnOpen
//    public void onOpen(Session session, @PathParam("roomId") String roomId) {
//        sessions.put(session.getId(), session);
//        System.out.println("连接建立: " + roomId);
//    }
//
//    @OnMessage
//    public void onMessage(String message, Session session) {
//        // 广播消息给所有客户端
//        for (Session s : sessions.values()) {
//            try {
//                s.getBasicRemote().sendText("收到: " + message);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    @OnClose
//    public void onClose(Session session) {
//        sessions.remove(session.getId());
//        System.out.println("连接关闭");
//    }
//
//    @OnError
//    public void onError(Session session, Throwable error) {
//        error.printStackTrace();
//    }
//}
