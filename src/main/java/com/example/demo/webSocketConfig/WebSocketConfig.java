package com.example.demo.webSocketConfig;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.example.demo.handler.WebSocketHandler;
import com.example.demo.utility.JwtHandshakeInterceptor;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer{

	
	private final WebSocketHandler webSocketHandler;
	private final JwtHandshakeInterceptor jwtInterceptor;

	public WebSocketConfig(WebSocketHandler webSocketHandler,JwtHandshakeInterceptor jwtInterceptor) {
	
		this.webSocketHandler = webSocketHandler;
		this.jwtInterceptor = jwtInterceptor;
	}

	@Override
	public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
		registry.addHandler(webSocketHandler,"/data")
		.addInterceptors(jwtInterceptor)
		.setAllowedOrigins("*");
	}
	
}
