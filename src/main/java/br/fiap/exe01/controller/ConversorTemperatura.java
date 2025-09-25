package br.fiap.exe01.controller;


import br.fiap.exe01.service.ConversorsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConversorTemperatura {
    private final ConversorsService sevice;

    public ConversorTemperatura(ConversorsService sevice){
        this.sevice =sevice;
    }
    @PostMapping("/converter")
   public String converter (@RequestParam double celsius, Model model){
        double fahenheit = sevice.logicaConversao(celsius);
        model.addAttribute("fahenheit", fahenheit);
        model.addAttribute("celsius", celsius);
        return "index";
    }

}
