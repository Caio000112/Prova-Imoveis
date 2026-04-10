package prova.Comodos.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import prova.Comodos.Models.ImovelModel;
import prova.Comodos.Repositorys.ImovelReposotory;

import java.util.List;

@Service
public class ImovelService {

    @Autowired
    private ImovelReposotory reposotory;

    public ImovelModel create (ImovelModel imovelModel){
        return reposotory.save(imovelModel);
    }

    public ImovelModel getId (Long id){
        return reposotory.findById(id).orElseThrow(()-> new RuntimeException("Imovel não encontrado"));
    }

    public List<ImovelModel> getAll(){
        return reposotory.findAll();
    }

    public ImovelModel update (Long id, ImovelModel imovelModel){
        ImovelModel novoImovel = reposotory.findById(id).get();
        novoImovel.setDescricao(imovelModel.getDescricao());
        novoImovel.setEndereco(imovelModel.getEndereco());

        return reposotory.save(novoImovel);
    }

    public void delete (Long id){
        reposotory.deleteById(id);
    }
}
