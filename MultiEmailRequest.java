package com.mahin.springBoot.email;


import lombok.Data;
import java.util.List;

@Data
public class MultiEmailRequest {
    private List<String> receivers;
    private String subject;
    private String body;
}
