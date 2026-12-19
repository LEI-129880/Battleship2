package restserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Página de estado do servidor da Batalha Naval.
 * <p>
 * Permite confirmar, num browser, que o contentor Docker está a correr
 * (por exemplo em {@code http://localhost:8080/}).
 *
 * @author Rafael Balão (129890)
 */
@RestController
public class StatusController {

	/**
	 * Devolve o estado do servidor e os endpoints disponíveis.
	 *
	 * @return um mapa com o nome do jogo, o estado e os endpoints
	 */
	@GetMapping("/")
	public Map<String, Object> status() {
		return Map.of(
				"game", "Battleship (Batalha Naval) – Grupo 129880/129890",
				"status", "running",
				"endpoints", Map.of(
						"register", "POST /register",
						"shots", "POST /game/{gameId}/shots"));
	}
}
