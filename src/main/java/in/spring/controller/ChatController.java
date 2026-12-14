package in.spring.controller;

import in.spring.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private AiService aiService;

    @GetMapping("/ask")
    public String askQuestion(@RequestParam(required = false, defaultValue = "Hello") String question) {
        return aiService.askAnything(question);
    }

    @PostMapping("/ask")
    public ChatResponse askQuestionPost(@RequestBody ChatRequest request) {
        String response = aiService.askAnything(request.getQuestion());
        return new ChatResponse(request.getQuestion(), response);
    }

    // Inner classes for JSON response
    public static class ChatRequest {
        private String question;

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }
    }

    public static class ChatResponse {
        private String question;
        private String answer;

        public ChatResponse(String question, String answer) {
            this.question = question;
            this.answer = answer;
        }

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }

        public String getAnswer() {
            return answer;
        }

        public void setAnswer(String answer) {
            this.answer = answer;
        }
    }
}

