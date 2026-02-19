package com.chakray.service;


import com.chakray.Model.User;
import com.chakray.Repository.UserRepository;
import com.chakray.Service.UserService;
import com.chakray.Util.AESUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AESUtil aesUtil;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateUserSuccessfully(){

        User user = new User();
        user.setEmail("test@test.com");
        user.setPassword("123456");

        when(aesUtil.encryption("123456")).thenReturn("encrypted123");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.createUser(user);

        assertNotNull(result);
        verify(userRepository, times(1)).save(any(User.class));
        verify(aesUtil, times(1)).encryption("123456");
    }

    @Test
    void shouldLoginSuccessfully(){
        User user = new User();
        user.setTaxId("ABC123");
        user.setPassword("encrypted123");

        when(userRepository.findByTaxId("ABC123")).thenReturn(Optional.of(user));

        when(aesUtil.decrypt("encrypted123")).thenReturn("123456");

        String response = userService.login("ABC123", "123456");

        assertEquals("Login successful", response);
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsWrong() {

        User user = new User();
        user.setTaxId("ABC123");
        user.setPassword("encrypted123");

        when(userRepository.findByTaxId("ABC123")).thenReturn(Optional.of(user));

        when(aesUtil.decrypt("encrypted123")).thenReturn("wrongpassword");
        assertThrows(Exception.class, () ->{
            userService.login("ABC123","123456");
        });

    }



}
