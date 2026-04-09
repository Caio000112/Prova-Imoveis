package prova.Comodos.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;


@Entity
@Table(name ="imovel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ImovelModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String descricao;
    private Date dataCompra;
    private String endereco;

    @OneToMany(mappedBy = "imovel",
    cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<ComodoModel>comodo;
}
