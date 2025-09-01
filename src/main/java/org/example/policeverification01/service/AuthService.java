package org.example.policeverification01.service;

import org.example.policeverification01.dto.AuthRequest;
import org.example.policeverification01.dto.RegisterRequest;

public interface AuthService {

    public void registerUser(RegisterRequest request);

    public String authenticateAndCreateJwt(AuthRequest request);
}
