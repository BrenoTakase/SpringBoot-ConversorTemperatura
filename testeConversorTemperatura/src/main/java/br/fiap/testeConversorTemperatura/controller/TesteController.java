package br.fiap.testeConversorTemperatura.controller;

import br.fiap.testeConversorTemperatura.service.ConversorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TesteController {

    private final ConversorService service;

    public TesteController(ConversorService service){
        this.service = service;
    }

    @PostMapping("/conversor")
    public String conversor(@RequestParam double celsius, Model model){
        double fahrenheit = service.paraFahrenheit(celsius);
        model.addAttribute("celsius", celsius);
        model.addAttribute("fahrenheit", fahrenheit);
        return "index";
    }
}
