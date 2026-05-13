package se.iths.sara.geminilabb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import se.iths.sara.geminilabb.model.Ask;
import se.iths.sara.geminilabb.repository.AskRepository;
import se.iths.sara.geminilabb.service.AskService;

@Controller
public class HomeController {

    private final AskRepository askRepository;
    private final AskService askService;

    public HomeController(AskRepository askRepository,
                          AskService askService) {

        this.askRepository = askRepository;
        this.askService = askService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/ask")
    public String ask(@RequestParam String prompt, Model model) {

        String answer = askService.askGemini(prompt);

        Ask ask = new Ask(prompt, answer);
        askRepository.save(ask);

        model.addAttribute("question", prompt);
        model.addAttribute("answer", answer);

        return "index";
    }

    @GetMapping("/history")
    public String history(Model model) {

        model.addAttribute("asks", askRepository.findAll());

        return "history";
    }
}