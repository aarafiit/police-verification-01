package org.example.policeverification01.dto;

import lombok.Data;
import org.example.policeverification01.entity.Role;

import java.util.Set;

@Data
public class RegisterRequest {
    private String pin;
    private String password;
    Set<Long> roleIds;
}
