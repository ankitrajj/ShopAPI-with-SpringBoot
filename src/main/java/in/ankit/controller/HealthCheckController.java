package in.ankit.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ankit.models.Category;
import in.ankit.services.CategoryService;

import java.net.InetAddress;
import java.util.List;

@RestController
@RequestMapping("/health_check")
@AllArgsConstructor
public class HealthCheckController {

    private final CategoryService categoryService;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        // perform addition health check here
        try {
            @SuppressWarnings("unused")
			List<Category> categories = categoryService.getAllCategories();
            String computerName = InetAddress.getLocalHost().getHostName();
            return ResponseEntity.ok("Oke, computer name: " + computerName);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("failed");
        }
    }
}
