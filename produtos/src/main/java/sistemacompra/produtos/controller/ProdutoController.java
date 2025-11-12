package sistemacompra.produtos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import sistemacompra.produtos.model.Produto;
import sistemacompra.produtos.repository.CategoriaRepository;
import sistemacompra.produtos.repository.ProdutoRepository;

@Controller
public class ProdutoController {
    
    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;


    // ADICIONAR PRODUTO
    @PostMapping("/adicionarProduto")
    public String adicionarProduto(@Valid @ModelAttribute Produto produto, BindingResult result, Model model) {
        try {
            produtoRepository.save(produto);
            return "redirect:/produto";
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao salvar o produto: " + e.getMessage());
            model.addAttribute("novoProduto", new Produto());
            model.addAttribute("produtos", produtoRepository.findAll());
            model.addAttribute("categorias", categoriaRepository.findAll());
            return "produto";
        }
    }

    // LISTAR PRODUTOS
    @GetMapping("/produto")
    public String listarProdutos(Model model) {
        model.addAttribute("novoProduto", new Produto());
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("modoEdicao", false);
        return "produto";
    }

    //EXCLUIR PRODUTO
    @PostMapping("/excluirProduto/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/produto";
    }

     // EDITAR PRODUTO
    @GetMapping("/editarProduto/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Produto inválido: " + id));

        model.addAttribute("produto", produto);
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("novoProduto", new Produto()); // 🔹 Adicionado — mantém o form de novo produto ativo
        model.addAttribute("modoEdicao", true);

        return "produto";
    }

       // SALVAR ALTERAÇÕES
    @PostMapping("/salvarEdicaoProduto/{id}")
    public String salvarEdicaoProduto(@PathVariable Long id, @ModelAttribute Produto produtoEditado) {
        Produto produtoExistente = produtoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Produto inválido: " + id));

        produtoExistente.setNome(produtoEditado.getNome());
        produtoExistente.setPreco(produtoEditado.getPreco());
        produtoExistente.setDescricao(produtoEditado.getDescricao());
        produtoExistente.setCategoria(produtoEditado.getCategoria());

        produtoRepository.save(produtoExistente);
        return "redirect:/produto";
    }
}
