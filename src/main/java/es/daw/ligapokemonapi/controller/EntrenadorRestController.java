import es.daw.ligapokemonapi.entity.Entrenador;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {
        List<EntrenadorResponse> respuesta = new ArrayList<>();
        for (Entrenador entrenador : entrenadorService.listar()) {
            respuesta.add(entrenadorMapper.toDto(entrenador));
        }
        return ResponseEntity.ok(respuesta);
    }
}