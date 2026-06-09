package com.paynexa.account_service.service;

import com.paynexa.account_service.dto.RegisterRequest;
import com.paynexa.account_service.dto.UserResponse;

public interface AccountService {

    UserResponse register(RegisterRequest request);

    UserResponse getUser(String userId);
}