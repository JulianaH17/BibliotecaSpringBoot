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

    @GetMapping("/editar/{id}")
    public String carregarEdicao(@PathVariable Long id, Model model) {

        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor inválido!"));

        model.addAttribute("novoAutor", autor);
        model.addAttribute("autores", autorRepository.findAll());

        return "autores/novo";
    }

    @PostMapping("/editar/{id}")
    public String editar(
            @PathVariable("id") Long id,
            @ModelAttribute("novoAutor") Autor autor){

        autor.setId(id);
        autorRepository.save(autor);

        return "redirect:/autores";
    }


    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id) {
        autorRepository.deleteById(id);

        return "redirect:/autores";
    }
}
