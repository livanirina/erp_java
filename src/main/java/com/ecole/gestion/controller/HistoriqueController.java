package com.ecole.gestion.controller;

import com.ecole.gestion.service.HistoriqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/historique")
public class HistoriqueController {

    @Autowired
    private HistoriqueService historiqueService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("operations", historiqueService.findRecents());
        model.addAttribute("pageTitle", "Historique des Opérations");
        return "historique/list";
    }
}
