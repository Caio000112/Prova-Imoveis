package prova.Comodos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prova.Comodos.Models.ImovelModel;
import prova.Comodos.Services.ImovelService;

import java.util.List;

@RestController
@RequestMapping("/imovel")
@CrossOrigin(origins = "http://localhost:4200")
public class ImovelController {

    @Autowired
    private ImovelService imovelService;

    @PostMapping
    public ResponseEntity create (@RequestBody ImovelModel imovelModel){
        return ResponseEntity.ok().body(imovelService.create(imovelModel));
    }

    @GetMapping
    public ResponseEntity<List<ImovelModel>> getAll(){
        return ResponseEntity.ok().body(imovelService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImovelModel> getId(@PathVariable Long id){
        return ResponseEntity.ok().body(imovelService.getId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImovelModel> update (@PathVariable Long id,@RequestBody ImovelModel imovelModel){
        imovelModel.setId(id);
        return ResponseEntity.ok().body(imovelService.update(id, imovelModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        imovelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
