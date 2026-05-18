package com.aula.spring_security.models;

import com.aula.spring_security.enums.UserEnums;

public record RegisterDTO(String login, String password, UserEnums role) {
}