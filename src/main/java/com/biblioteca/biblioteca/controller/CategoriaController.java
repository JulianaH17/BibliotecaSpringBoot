package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.model.Categoria;
import com.biblioteca.biblioteca.repository.CategoriaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String cadastrarCategoria(Model model) {
        model.addAttribute("novaCategoria", new Categoria());
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "categoria/cadastro";
    }

    @PostMapping
    public String cadastrarCategoria(@ModelAttribute("novaCategoria") Categoria categoria) {
        categoriaRepository.save(categoria);

        return "redirect:/categoria";
    }

    @GetMapping("/editar/{id}")
    public String carregarEdicao(@PathVariable Long id, Model model) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria inválida!"));

        model.addAttribute("novaCategoria", categoria);
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "categoria/cadastro";
    }

    @PostMapping("/editar/{id}")
    public String editarCategoria(
            @PathVariable Long id,
            @ModelAttribute("novaCategoria") Categoria categoria) {

        categoria.setId(id);
        categoriaRepository.save(categoria);

        return "redirect:/categoria";
    }

    @PostMapping("/excluir/{id}")
    public String excluirCategoria(@PathVariable Long id) {
        categoriaRepository.deleteById(id);

        return "redirect:/categoria";
    }
}
