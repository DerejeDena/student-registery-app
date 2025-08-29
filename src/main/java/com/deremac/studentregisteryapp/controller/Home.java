package com.deremac.studentregisteryapp.controller;

import com.deremac.studentregisteryapp.entity.User;
import com.deremac.studentregisteryapp.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequestMapping()
public class Home {

    private final UserService userService;

    public Home(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @GetMapping("/")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping(value = "/login")
    public String login(@Valid @ModelAttribute("user") User user,
                        BindingResult result, Model model){
        if (result.hasErrors()) {
            return "login";
        }
        if(!userService.checkUser(user.getUsername(), user.getPassword())){
            model.addAttribute("error", "Invalid username or password");
            return "login";
         }

        return "redirect:/students/list?success";

    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("user") User user,
                        BindingResult result, Model model){
        if (result.hasErrors()) {
            return "signup";
        }
        User existingUser = userService.findByEmail(user.getEmail());
        if (existingUser != null) {
            model.addAttribute("error", "User's already exists!");
            return "signup";
        }
        userService.save(user);
        model.addAttribute("user", new User());
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logoutPage(Model model) {
        model.addAttribute("user", new User());
        return "login"; // Redirect to login page
    }
    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        request.getSession().invalidate(); // Invalidate session
        return "redirect:/login"; // Redirect to login page
    }
}
