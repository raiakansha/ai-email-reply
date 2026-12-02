package com.email.email_writer.controller;

import com.email.email_writer.controller.service.EmailGeneratorService;
import com.email.email_writer.request.EmailRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
public class EmailGeneratorController {

    private final EmailGeneratorService emailGeneratorService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest request) {
        String resposne = emailGeneratorService.generateEmailReply(request);
        return ResponseEntity.ok(resposne);
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<String> handleWebClientError(WebClientResponseException ex) {
        String message = "Gemini API request failed (" + ex.getStatusCode().value() + " " + ex.getStatusText() + "). Please try again.";
        return ResponseEntity.status(ex.getStatusCode()).body(message);
    }
}
