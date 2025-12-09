package llm_comparison_copy.copy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/anthropic")
@CrossOrigin("*")
public class deepController {

    @Value("${spring.ai.ollama.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/{message}")
    public ResponseEntity<String> getResponse(@PathVariable String message) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-coder:1.3b");
        requestBody.put("prompt", message);
        requestBody.put("stream", false);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(baseUrl + "/api/generate", request, Map.class);

        String output = (String) response.getBody().get("response");
        return ResponseEntity.ok(output);
    }
}
