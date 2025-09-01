package org.example.policeverification01.service;

import org.example.policeverification01.dto.ForgetRequest;

public interface ForgetPasswordService {
    void forgetPassword(String emailOrPin);

    void resetPassword(String token, String newPassword);
}
