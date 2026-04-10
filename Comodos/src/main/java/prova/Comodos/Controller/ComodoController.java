package prova.Comodos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prova.Comodos.Models.ComodoModel;
import prova.Comodos.Models.ImovelModel;
import prova.Comodos.Services.ComodoService;

import java.util.List;

@RestController
@RequestMapping("/comodo")
@CrossOrigin(origins = "http://localhost:4200")
public class ComodoController {

    @Autowired
    private ComodoService comodoService;

    @PostMapping("/{imovelid}")
    public ResponseEntity create(@PathVariable Long imovelid, @RequestBody ComodoModel comodoModel){
        return ResponseEntity.ok().body(comodoService.create(imovelid, comodoModel));
    }

    @GetMapping
    public ResponseEntity<List<ComodoModel>> getAll(){
        return ResponseEntity.ok().body(comodoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComodoModel> getId(@PathVariable Long id){
        return ResponseEntity.ok().body(comodoService.getId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComodoModel> update (@PathVariable Long id,@RequestBody ComodoModel comodoModel){
        comodoModel.setId(id);
        return ResponseEntity.ok().body(comodoService.update(id, comodoModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        comodoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
