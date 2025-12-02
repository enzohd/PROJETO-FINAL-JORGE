package br.com.enzohd.Vendedores.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "vendedor")
@AllArgsConstructor
@NoArgsConstructor
//another way to define ecapsulating methods
@Data
public class VendedorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "nome", length = 50, nullable = false)
    private String nome;
    //relationship - mudei pra onetomany pq é um vendedor pra varias carteira
    //definindo o vendedor como dondo da carteira, mapeando o codigo do vendedor para a carteira
    @OneToMany(mappedBy = "vendedor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<CarteiraModel> carteiras;
}
