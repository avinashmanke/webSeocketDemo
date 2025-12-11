package com.example.demo.handler;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class WebSocketHandler extends TextWebSocketHandler {
	private List<WebSocketSession> sessions=new ArrayList<>();
	private int counter= 1;
	
	
	@Override
	public void afterConnectionEstablished(WebSocketSession session )throws Exception{
		sessions.add(session);
		System.out.println("Websocket connectin established "+session.getId());
	}
	@Override
	protected void handleTextMessage(WebSocketSession session,TextMessage message) throws Exception{
		System.out.println("Client sent : "+message.getPayload());
		if(message.toString().contains("Hi"))
		session.sendMessage(new TextMessage("hello how can i help you?"));
		else
			session.sendMessage(new TextMessage("invalid reply"));
		
	}
	
	@Override
	public void afterConnectionClosed(WebSocketSession session,org.springframework.web.socket.CloseStatus status) throws Exception{
	sessions.remove(session);	
	}
	
	public void broadMessage() {
		String message="Hi from Avinash "+counter++;
		System.out.println(message+"TTTT");
		for (WebSocketSession webSocketSession : sessions) {
			try {
				webSocketSession.sendMessage(new TextMessage(message));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
