package com.project1.spring_boot_url_shortner;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("title","URL Shortner - Tymeleaf");
        return "about";
    }
}
