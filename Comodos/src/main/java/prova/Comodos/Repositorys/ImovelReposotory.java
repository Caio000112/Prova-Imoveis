package prova.Comodos.Repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import prova.Comodos.Models.ImovelModel;

@Repository
public interface ImovelReposotory extends JpaRepository<ImovelModel, Long> {

}
