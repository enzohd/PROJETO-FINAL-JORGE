package br.com.enzohd.Vendedores.repository;

import br.com.enzohd.Vendedores.model.VendedorModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VendedorRepository extends
        JpaRepository<VendedorModel, Long> {
    public Page<VendedorModel> findByNomeContainsIgnoreCase(String nome, Pageable pageable);

    public Page<VendedorModel> findAll(Pageable pageable);

}