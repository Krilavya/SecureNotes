
package com.example.securedata.controller;

import com.example.securedata.service.RegistrationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final RegistrationService registrationService;

    public AuthController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("form") RegisterForm form,
            BindingResult result,
            Model model) {
        System.out.println(">>> POST REGISTER CONTROLLER HIT <<<");
        System.out.println("Email received: " + form.getEmail());

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue(
                    "confirmPassword",
                    "mismatch",
                    "Passwords do not match."
            );
        }

        if (result.hasErrors()) {
            return "register";
        }
        try {
            System.out.println("REGISTER REQUEST RECEIVED: " + form.getEmail());

            registrationService.register(
                    form.getFullName(),
                    form.getEmail(),
                    form.getPassword()
            );

            System.out.println("USER REGISTERED SUCCESSFULLY");

            return "redirect:/login?registered";

        } catch (IllegalArgumentException ex) {
            model.addAttribute("registrationError", ex.getMessage());
            return "register";
        }
    }
        public static class RegisterForm {

            @NotBlank
            @Size(min = 2, max = 80)
            private String fullName;

            @NotBlank
            @Email
            @Size(max = 120)
            private String email;

            @NotBlank
            @Size(min = 8, max = 100)
            private String password;

            @NotBlank
            private String confirmPassword;

            public String getFullName() {
                return fullName;
            }

            public void setFullName(String fullName) {
                this.fullName = fullName;
            }

            public String getEmail() {
                return email;
            }

            public void setEmail(String email) {
                this.email = email;
            }

            public String getPassword() {
                return password;
            }

            public void setPassword(String password) {
                this.password = password;
            }

            public String getConfirmPassword() {
                return confirmPassword;
            }

            public void setConfirmPassword(String confirmPassword) {
                this.confirmPassword = confirmPassword;
            }
        }
    }