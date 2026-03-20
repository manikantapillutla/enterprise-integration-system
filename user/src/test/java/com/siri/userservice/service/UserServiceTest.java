//package com.siri.userservice.service;
//
//
//import com.siri.userservice.model.User;
//import com.siri.userservice.repository.UserRepository;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//@SpringBootTest
//public class UserServiceTest {
//    @Autowired
//    private UserService userService;
//
//    @MockBean
//    private UserRepository userRepository;
//
//    @Test
//    public void testRegisterUser() {
//        User user = new User();
//        user.setUsername("testuser");
//        user.setPassword("password");
//
//        Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(user);
//
//        User registeredUser = userService.registerUser(user);
//
//        assertEquals("testuser", registeredUser.getUsername());
//    }
//}
