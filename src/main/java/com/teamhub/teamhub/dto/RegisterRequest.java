package com.teamhub.teamhub.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String name;
    private Integer entryYear;
    private Integer jerseyNumber;
    private String position;
}