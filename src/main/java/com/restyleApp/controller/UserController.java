package com.restyleApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.restyleApp.entity.User;
import com.restyleApp.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Open Register Page
    
    @GetMapping("/")
    public String homePage() {

        return "index";
    }
    
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Save User
    @PostMapping("/saveUser")
    public String saveUser(User user) {

        userService.registerUser(user);

        return "redirect:/login";
    }

    // Open Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/loginUser")
    public String loginUser(User user,
                            HttpSession session,
                            Model model) {

        User validUser =
                userService.loginUser(
                        user.getEmail(),
                        user.getPassword());

        if(validUser != null) {

            // SAVE USER IN SESSION
            session.setAttribute(
                    "loggedInUser",
                    validUser);

            return "redirect:/dashboard";
        }

        else {

            model.addAttribute(
                    "error",
                    "Invalid Email or Password");

            return "login";
        }
    }
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {

        User user =
                (User) session.getAttribute("loggedInUser");

        if(user == null) {

            return "redirect:/login";
        }

        return "dashboard";
    }
}