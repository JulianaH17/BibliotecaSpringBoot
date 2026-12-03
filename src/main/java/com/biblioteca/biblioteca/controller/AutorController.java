package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.model.Autor;
import com.biblioteca.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/autores")
public class AutorController {

    private final AutorRepository autorRepository;

    public AutorController(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @GetMapping
    public String novoAutores(Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        model.addAttribute("novoAutor", new Autor());

        return "autores/novo";
    }

    @PostMapping
    public String cadastrar(@ModelAttribute ("novoAutor") Autor autor) {
        autorRepository.save(autor);

        return "redirect:/autores";
    }

    @PostMapping("/editar/{index}")
    public String editar(@PathVariable Long id, Model model){
        Autor autor = autorRepository.findById(id).orElseThrow(() -> new RuntimeException("Autor inválido!"));

        model.addAttribute("autor", autor);
        return "autores/novo";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id) {
        autorRepository.deleteById(id);

        return "redirect:/autores";
    }
}
