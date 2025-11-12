package sistemacompra.produtos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import sistemacompra.produtos.model.Categoria;
import sistemacompra.produtos.repository.CategoriaRepository;

@Controller
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;



     // ADICIONAR CATEGORIA
    @PostMapping("/adicionarCategoria")
    public String adicionarCategoria(@ModelAttribute Categoria categoria) {
        categoriaRepository.save(categoria);
        return "redirect:/categoria";
    }

    // LISTAR CATEGORIAS
    @GetMapping("/categoria")
    public String listarCategorias(Model model) {
        model.addAttribute("novaCategoria", new Categoria());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("modoEdicao", false); // página começa no modo normal
        return "categoria";
    }


    // EXCLUIR CATEGORIA
    @PostMapping("/excluirCategoria/{id}")
    public String excluirCategoria(@PathVariable Long id) {
        categoriaRepository.deleteById(id);
        return "redirect:/categoria";
    }

    // EDITAR CATEGORIA
    @GetMapping("/editarCategoria/{id}")
    public String editarCategoria(@PathVariable Long id, Model model) {
        Categoria categoria = categoriaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Categoria inválida: " + id));

        model.addAttribute("categoria", categoria);
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("modoEdicao", true);
        return "categoria";
    }

    // SALVAR ALTERAÇÕES
    @PostMapping("/salvarEdicaoCategoria/{id}")
    public String salvarEdicaoCategoria(@PathVariable Long id, @ModelAttribute Categoria categoriaEditada) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Categoria inválida: " + id));

        categoriaExistente.setNome(categoriaEditada.getNome());
        categoriaRepository.save(categoriaExistente);
        return "redirect:/categoria";
    }
}
