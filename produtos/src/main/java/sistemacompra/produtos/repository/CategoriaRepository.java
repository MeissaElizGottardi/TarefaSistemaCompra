package sistemacompra.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sistemacompra.produtos.model.Categoria;

@Repository
public interface  CategoriaRepository extends JpaRepository<Categoria, Long>{} 
