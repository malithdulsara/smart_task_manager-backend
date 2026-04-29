package lk.icet.smart_task_manager.controller;

import lk.icet.smart_task_manager.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AiController {

    private final AiService aiService;

    @GetMapping("/suggest")
    public ResponseEntity<String> suggestSubTasks(@RequestParam String task) {
        String suggestion = aiService.getSubTaskSuggestions(task);
        return ResponseEntity.ok(suggestion);
    }
}