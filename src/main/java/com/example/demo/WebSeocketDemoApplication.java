package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.example.demo.handler.WebSocketHandler;
import com.example.demo.utility.JwtUtil;


@SpringBootApplication
@EnableScheduling
public class WebSeocketDemoApplication implements CommandLineRunner{
	
	
	@Autowired
	private WebSocketHandler webSocketHandler;
	
	
	public static void main(String[] args) {
		SpringApplication.run(WebSeocketDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		startBroadCasting();
		
	}
	private void startBroadCasting() {
		
		/*new Thread(()->{
			try {
				while(true) {
					webSocketHandler.broadMessage();
					Thread.sleep(3000);
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}).start();*/
		JwtUtil util = new JwtUtil();
	    System.out.println(util.generateToken("testuser"));
		webSocketHandler.broadMessage();
	}

}
