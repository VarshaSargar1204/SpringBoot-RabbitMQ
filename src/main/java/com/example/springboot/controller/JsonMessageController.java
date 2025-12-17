package com.example.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.Publisher.RabbitMQJsonProducer;
import com.example.springboot.dto.User;

@RestController
@RequestMapping("/api/v1")
public class JsonMessageController {
	
	private RabbitMQJsonProducer jsonProducer;

	public JsonMessageController(RabbitMQJsonProducer jsonProducer) {
		this.jsonProducer = jsonProducer;
	}
	
	@PostMapping("/publish")
	public ResponseEntity<String> sendJsonMessage(@RequestBody User user){
		jsonProducer.sendJsonMessage(user);
		return ResponseEntity.ok("JSON message sent to RabbitMQ...");
	}
	

}
