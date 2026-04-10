package prova.Comodos.Repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import prova.Comodos.Models.ComodoModel;

@Repository
public interface ComodoRepository extends JpaRepository<ComodoModel, Long>{
}
