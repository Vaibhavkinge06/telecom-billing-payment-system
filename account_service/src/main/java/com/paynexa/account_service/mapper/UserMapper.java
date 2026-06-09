package com.paynexa.account_service.mapper;

import com.paynexa.account_service.dto.UserResponse;
import com.paynexa.account_service.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        if (user == null) {
            return null;
        }

        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setMobileNumber(user.getMobileNumber());
        response.setStatus(user.getStatus() != null ? user.getStatus().name() : null);

        return response;
    }
}