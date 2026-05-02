package myy803.socialbookstore.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class MainController {

    @GetMapping("/dashboard")
    public String getUserMainMenu() {
        return "user/dashboard";
    }
}

