package dk.introspring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexController {


    @GetMapping ("/index")
    public String index(Model model) {
        model.addAttribute("message", "Hej med dig!");
        return "index";
    }
    @PostMapping ("/index")
    public String submit(Model model, @RequestParam String navn) {
        model.addAttribute("navn", navn);
        return "result";
    }
}
