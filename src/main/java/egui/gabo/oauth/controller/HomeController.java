package egui.gabo.oauth.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;

/**
 * Controller for handling home page requests.
 */
@RestController
public class HomeController {

	/**
	 * Handles the root endpoint ("/") request.
	 * <p>
	 * This method allows authenticated users to verify their login status.
	 * </p>
	 *
	 * @return a {@link ResponseEntity} containing a success message indicating
	 *         correct login.
	 */
	@GetMapping("/")
	public ResponseEntity<String> loged() {

		return ResponseEntity.ok("You have logged correctly");
	}
}
