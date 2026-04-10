package prova.Comodos.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import prova.Comodos.Models.ComodoModel;
import prova.Comodos.Models.ImovelModel;
import prova.Comodos.Repositorys.ComodoRepository;
import prova.Comodos.Repositorys.ImovelReposotory;

import java.util.List;

@Service
public class ComodoService {
    @Autowired
    private ComodoRepository comodoRepository;

    @Autowired
    private ImovelReposotory imovelReposotory;

    public ComodoModel create (Long imovelid, ComodoModel comodoModel){
        ImovelModel imovelModel = imovelReposotory.findById(imovelid).orElseThrow(()-> new RuntimeException("Imovel não encontrado"));
        comodoModel.setImovel(imovelModel);
        return comodoRepository.save(comodoModel);
    }

    public ComodoModel getId (Long id){
        return comodoRepository.findById(id).orElseThrow(()-> new RuntimeException("Comodo não encontrado"));
    }

    public List<ComodoModel> getAll(){
        return comodoRepository.findAll();
    }

    public ComodoModel update(Long id, ComodoModel comodoModel){
        ComodoModel novoComodo = comodoRepository.findById(id).get();
        novoComodo.setNome(comodoModel.getNome());

        return comodoRepository.save(novoComodo);
    }

    public void delete(Long id){
        imovelReposotory.deleteById(id);
    }
}
