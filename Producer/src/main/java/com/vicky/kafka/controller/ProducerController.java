package com.vicky.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vicky.kafka.model.Course;
import com.vicky.kafka.service.ProducerService;

@RestController
public class ProducerController {
	
	@Autowired
	ProducerService service;

	public ResponseEntity<String> addCourse(@RequestBody Course course){
		String response = service.sendMessage(course);
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
}


/*
test test 4fefewfew
*/