package com.mahin.springBoot.email;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService){
        this.emailService=emailService;
    }

    //single receiver
    @PostMapping("/single")
    public String sendSingle(@RequestBody EmailRequest request){
        emailService.sendMail(
                request.getTo(),
                request.getSubject(),
                request.getBody()
        );
        return "Single email send request received!";
    }

    //Multiple receiver (loop)
    @PostMapping("/multi-loop")
    public String sendMultiLoop(@RequestBody MultiEmailRequest request) {

        emailService.sendToMultipleReceivers(
                request.getReceivers(),
                request.getSubject(),
                request.getBody()
        );

        return "Multiple emails (loop) sending in background!";
    }

    //Multiple Receiver (one email to all)

    @PostMapping("/multi-single")
    public String sendMultiSingle(@RequestBody MultiEmailRequest request){

        emailService.sendToAllInOneMail(
                request.getReceivers().toArray(new String[0]),
                request.getSubject(),
                request.getBody()
        );

        return "Single email sent to all receivers!";
    }

}
