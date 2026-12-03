package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.model.Autor;
import com.biblioteca.biblioteca.model.Categoria;
import com.biblioteca.biblioteca.model.Livro;
import com.biblioteca.biblioteca.repository.AutorRepository;
import com.biblioteca.biblioteca.repository.CategoriaRepository;
import com.biblioteca.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroController(LivroRepository livroRepository, AutorRepository autorRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String listaLivros(Model model) {
        //envia os livros encontrados p/ a página HTTP com o nome livros
        model.addAttribute("livros", livroRepository.findAll()); //solicita ao repository todos os livros cadastrados no bd
        model.addAttribute("autores", autorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        //cria um objeto Livro vazio e disponibiliza para o forms
        model.addAttribute("novoLivro", new Livro());

        //informa p/ o spring qual página deverá ser mostrada
        return "livros/form";
    }

    @PostMapping
    public String cadastrar(
            @ModelAttribute("novoLivro") Livro livro,
            @RequestParam Long autorId,
            @RequestParam Long categoriaId) {

        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new RuntimeException("Autor inválido!"));

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoria inválida!"));

        livro.setAutor(autor);
        livro.setCategoria(categoria);

        livroRepository.save(livro);

        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro inválido!"));

        model.addAttribute("novoLivro", livro);
        model.addAttribute("livros", livroRepository.findAll());
        model.addAttribute("autores", autorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "livros/form";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        livroRepository.deleteById(id);

        return "redirect:/livros";
    }
}
