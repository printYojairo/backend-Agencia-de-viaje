package viajes_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import viajes_backend.dto.ContactRequest;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin("*")
public class ContactController {

    @PostMapping
    public ResponseEntity<?> sendContact(@RequestBody ContactRequest req) {
        // Por ahora solo log
        System.out.println("Nuevo contacto: " + req);
        return ResponseEntity.ok(Map.of("ok", true));
    }
}
