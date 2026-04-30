package se.iths.sofia.springgemini.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import se.iths.sofia.springgemini.repository.QuestionAnswerRepository;
import se.iths.sofia.springgemini.service.GeminiService;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class HomeController {

    private final GeminiService geminiService;
    private final QuestionAnswerRepository repository;

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt, Model model) {

        String answer = geminiService.askGemini(prompt);


        model.addAttribute("prompt", prompt);
        model.addAttribute("answer", answer);
        return "index";
    }

    @GetMapping
    public String index() {
        return "index";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("questions", repository.findAll());
        return "history";
    }


}