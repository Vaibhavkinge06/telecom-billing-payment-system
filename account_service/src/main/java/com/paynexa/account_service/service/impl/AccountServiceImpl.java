package com.paynexa.account_service.service.impl;

import com.paynexa.account_service.dto.RegisterRequest;
import com.paynexa.account_service.dto.UserRegisteredEvent;
import com.paynexa.account_service.dto.UserResponse;
import com.paynexa.account_service.entity.User;
import com.paynexa.account_service.kafka.UserRegistrationProducer;
import com.paynexa.account_service.mapper.UserMapper;
import com.paynexa.account_service.repository.UserRepository;
import com.paynexa.account_service.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserRegistrationProducer userRegistrationProducer;

    public AccountServiceImpl(UserRepository userRepository,
                              UserMapper userMapper,
                              UserRegistrationProducer userRegistrationProducer) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.userRegistrationProducer = userRegistrationProducer;
    }

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        // Check if email exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered: " + request.getEmail());
        }

        // Check if mobile number exists
        if (userRepository.findByMobileNumber(request.getMobileNumber()).isPresent()) {
            throw new RuntimeException("Mobile number already registered: " + request.getMobileNumber());
        }

        // Create new user
        String userId = UUID.randomUUID().toString();
        User user = new User(
                userId,
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getMobileNumber()
        );

        // Save user
        User savedUser = userRepository.save(user);
        log.info("User registered successfully with userId: {}", savedUser.getUserId());

        // Create and publish event - MAKE SURE THE ORDER MATCHES THE CONSTRUCTOR
        UserRegisteredEvent event = new UserRegisteredEvent(
                savedUser.getUserId(),     // userId
                savedUser.getEmail(),      // email
                savedUser.getMobileNumber(), // mobileNumber
                savedUser.getFirstName(),   // firstName
                savedUser.getLastName()     // lastName
        );
        userRegistrationProducer.publish(event);

        // Return response
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUser(String userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return userMapper.toResponse(user);
    }
}