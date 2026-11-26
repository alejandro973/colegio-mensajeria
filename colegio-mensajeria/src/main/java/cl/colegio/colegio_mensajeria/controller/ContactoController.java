package cl.colegio.colegio_mensajeria.controller;

import cl.colegio.colegio_mensajeria.model.Contacto;
import cl.colegio.colegio_mensajeria.service.ContactoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "http://localhost:5173")
public class ContactoController {

    private final ContactoService service;

    public ContactoController(ContactoService service) {
        this.service = service;
    }

    // CREATE - Registrar un nuevo contacto
    @PostMapping
    public ResponseEntity<Contacto> guardar(@RequestBody Contacto contacto) {
        Contacto guardado = service.guardar(contacto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // READ - Listar todos los contactos
    @GetMapping
    public List<Contacto> listar() {
        return service.listar();
    }

    // UPDATE - Actualizar estado a ATENDIDO por ID
    @PutMapping("/{id}")
    public ResponseEntity<Contacto> marcarAtendido(@PathVariable Long id) {
        return ResponseEntity.ok(service.marcarAtendido(id));
    }

    // DELETE - Eliminar un contacto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}