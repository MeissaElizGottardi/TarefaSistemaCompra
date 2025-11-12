package sistemacompra.produtos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import sistemacompra.produtos.repository.CategoriaRepository;
import sistemacompra.produtos.repository.ProdutoRepository;

@Controller
public class MenuController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/")
    public String paginaInicial(Model model) {
        long totalProdutos = produtoRepository.count();
        long totalCategorias = categoriaRepository.count();

        model.addAttribute("totalProdutos", totalProdutos);
        model.addAttribute("totalCategorias", totalCategorias);

        return "index"; // nome do arquivo index.html
    }
}
