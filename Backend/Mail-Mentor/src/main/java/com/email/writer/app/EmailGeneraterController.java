package com.email.writer.app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailGeneraterController {
	
		private final EmailGeneraterService emailGeneraterService;		
		
		@PostMapping("/generate")
		public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest){
			String response = emailGeneraterService.generateEmailReply(emailRequest);
			return ResponseEntity.ok(response);
		}

		public EmailGeneraterController(EmailGeneraterService emailGeneraterService) {
			this.emailGeneraterService = emailGeneraterService;
		}
		
}
