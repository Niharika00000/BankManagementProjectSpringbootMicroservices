/*
 * package com.example.demo.controller;
 * 
 * import com.example.demo.client.CustomerClient; import
 * com.example.demo.dto.CustomerDto; import com.example.demo.dto.LoginRequest;
 * import com.example.demo.dto.SignupRequest; import
 * com.example.demo.util.ErrorMessageExtractor; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpSession; import jakarta.validation.Valid; import
 * lombok.RequiredArgsConstructor; import
 * org.springframework.stereotype.Controller; import
 * org.springframework.ui.Model; import
 * org.springframework.validation.BindingResult; import
 * org.springframework.web.bind.annotation.*; import
 * org.springframework.web.servlet.mvc.support.RedirectAttributes;
 * 
 * @Controller
 * 
 * @RequiredArgsConstructor public class AuthController {
 * 
 * public static final String SESSION_KEY = "loggedInCustomer";
 * 
 * private final CustomerClient customerClient;
 * 
 * @GetMapping("/login") public String loginForm(HttpSession session, Model
 * model) { if (session.getAttribute(SESSION_KEY) != null) { return
 * "redirect:/"; } if (!model.containsAttribute("loginRequest")) {
 * model.addAttribute("loginRequest", new LoginRequest()); } return
 * "auth/login"; }
 * 
 * @PostMapping("/login") public String
 * login(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
 * BindingResult result, HttpServletRequest request, Model model) { if
 * (result.hasErrors()) { return "auth/login"; } try { CustomerDto customer =
 * customerClient.login(loginRequest);
 * request.getSession(true).setAttribute(SESSION_KEY, customer); return
 * "redirect:/"; } catch (Exception e) { model.addAttribute("errorMessage",
 * "Invalid email or password. Please try again."); return "auth/login"; } }
 * 
 * @GetMapping("/signup") public String signupForm(HttpSession session, Model
 * model) { if (session.getAttribute(SESSION_KEY) != null) { return
 * "redirect:/"; } if (!model.containsAttribute("signupRequest")) {
 * model.addAttribute("signupRequest", new SignupRequest()); } return
 * "auth/signup"; }
 * 
 * @PostMapping("/signup") public String
 * signup(@Valid @ModelAttribute("signupRequest") SignupRequest signupRequest,
 * BindingResult result, Model model, RedirectAttributes redirectAttributes) {
 * if (signupRequest.getPassword() != null &&
 * !signupRequest.getPassword().equals(signupRequest.getConfirmPassword())) {
 * result.rejectValue("confirmPassword", "password.mismatch",
 * "Passwords do not match"); }
 * 
 * if (result.hasErrors()) { return "auth/signup"; }
 * 
 * CustomerDto customer = new CustomerDto();
 * customer.setName(signupRequest.getName());
 * customer.setEmail(signupRequest.getEmail());
 * customer.setPhoneNumber(signupRequest.getPhoneNumber());
 * customer.setAddress(signupRequest.getAddress());
 * customer.setCity(signupRequest.getCity());
 * customer.setIdentityNumber(signupRequest.getIdentityNumber());
 * customer.setAge(signupRequest.getAge());
 * customer.setPassword(signupRequest.getPassword());
 * 
 * try { customerClient.createCustomer(customer);
 * redirectAttributes.addFlashAttribute("successMessage",
 * "Account created successfully. Please log in."); return "redirect:/login"; }
 * catch (Exception e) { model.addAttribute("errorMessage",
 * ErrorMessageExtractor.extract(e)); signupRequest.setPassword(null);
 * signupRequest.setConfirmPassword(null); return "auth/signup"; } }
 * 
 * @GetMapping("/logout") public String logout(HttpSession session) {
 * session.invalidate(); return "redirect:/login"; }
 * 
 * }
 */



package com.example.demo.controller;

import com.example.demo.client.CustomerClient;
import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.SignupRequest;
import com.example.demo.util.ErrorMessageExtractor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    public static final String SESSION_KEY = "loggedInCustomer";

    private final CustomerClient customerClient;

    @GetMapping("/login")
    public String loginForm(HttpSession session, Model model) {

        if (session.getAttribute(SESSION_KEY) != null) {
            return "redirect:/";
        }

        if (!model.containsAttribute("loginRequest")) {
            model.addAttribute("loginRequest", new LoginRequest());
        }

        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
                        BindingResult result,
                        HttpServletRequest request,
                        Model model) {

        if (result.hasErrors()) {
            return "auth/login";
        }

        try {

            CustomerDto customer = customerClient.login(loginRequest);

            request.getSession(true).setAttribute(SESSION_KEY, customer);

            return "redirect:/";

        } catch (Exception e) {

            model.addAttribute("errorMessage",
                    "Invalid email or password. Please try again.");

            return "auth/login";
        }
    }

    @GetMapping("/signup")
    public String signupForm(HttpSession session, Model model) {

        if (session.getAttribute(SESSION_KEY) != null) {
            return "redirect:/";
        }

        if (!model.containsAttribute("signupRequest")) {
            model.addAttribute("signupRequest", new SignupRequest());
        }

        return "auth/signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("signupRequest") SignupRequest signupRequest,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (signupRequest.getPassword() != null &&
                !signupRequest.getPassword().equals(signupRequest.getConfirmPassword())) {

            result.rejectValue("confirmPassword",
                    "password.mismatch",
                    "Passwords do not match");
        }

        if (result.hasErrors()) {
            return "auth/signup";
        }

        CustomerDto customer = new CustomerDto();

        customer.setName(signupRequest.getName());
        customer.setEmail(signupRequest.getEmail());
        customer.setPhoneNumber(signupRequest.getPhoneNumber());
        customer.setAddress(signupRequest.getAddress());
        customer.setCity(signupRequest.getCity());
        customer.setIdentityNumber(signupRequest.getIdentityNumber());
        customer.setAge(signupRequest.getAge());
        customer.setPassword(signupRequest.getPassword());

        System.out.println("======================================");
        System.out.println("WEB PORTAL SIGNUP");
        System.out.println("Name      : " + customer.getName());
        System.out.println("Email     : " + customer.getEmail());
        System.out.println("Password  : " + customer.getPassword());
        System.out.println("======================================");

        try {

            CustomerDto savedCustomer = customerClient.createCustomer(customer);

            System.out.println("Customer created successfully");
            System.out.println(savedCustomer);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Account created successfully. Please log in."
            );

            return "redirect:/login";

        } catch (Exception e) {

            e.printStackTrace();

            model.addAttribute(
                    "errorMessage",
                    ErrorMessageExtractor.extract(e)
            );

            signupRequest.setPassword(null);
            signupRequest.setConfirmPassword(null);

            return "auth/signup";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}





