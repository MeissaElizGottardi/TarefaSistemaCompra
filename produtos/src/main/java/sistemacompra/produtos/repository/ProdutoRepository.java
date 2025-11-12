package sistemacompra.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sistemacompra.produtos.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{    
    
}
