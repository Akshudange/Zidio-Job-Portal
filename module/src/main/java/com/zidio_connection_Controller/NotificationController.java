package com.zidio_connection_Controller;


import com.zidio_connection_DTO.EmailRequestDTO;
import com.zidio_connection_Service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
public class NotificationController {

    @Autowired
    private EmailService emailService;


    @PostMapping("/send")
    public ResponseEntity<String>send(@RequestBody EmailRequestDTO dto){
        emailService.sendEmail(dto);
        return ResponseEntity.ok("EmailSent Successfully");
    }

    @PostMapping("/sene-invoice")
    public ResponseEntity<String> sendInvoice(@RequestBody EmailRequestDTO dto,@RequestParam String filePath) throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            return ResponseEntity.badRequest().body("File not found at path: " + filePath);
        }
        emailService.sendEmailWithAttachmentFile(dto,file);
        return ResponseEntity.ok("Invoice Email sent Successfully");

    }

}
