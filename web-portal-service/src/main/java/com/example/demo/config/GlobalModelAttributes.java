package com.example.demo.config;

import com.example.demo.controller.AuthController;
import com.example.demo.dto.CustomerDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Makes the logged-in customer (if any) available to every Thymeleaf view as
 * "currentCustomer", so shared fragments like the nav bar can show a
 * Login/Sign Up link or a welcome message + Logout link without every
 * controller having to add it manually.
 */
@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("currentCustomer")
    public CustomerDto currentCustomer(HttpSession session) {
        Object customer = session.getAttribute(AuthController.SESSION_KEY);
        return customer instanceof CustomerDto ? (CustomerDto) customer : null;
    }

}
