package br.com.enzohd.Vendedores.repository;

import br.com.enzohd.Vendedores.model.CarteiraModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarteiraRepository extends JpaRepository<CarteiraModel, Long> {
    Page<CarteiraModel> findByNomeContainsIgnoreCase(String nome, Pageable pageable);
}