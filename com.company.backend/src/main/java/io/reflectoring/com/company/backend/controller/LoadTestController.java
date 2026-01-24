package io.reflectoring.com.company.backend.controller; //this file belong to this folder

import io.reflectoring.com.company.backend.MessageDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController //@RestController tells spring this class will handle web requests
//This is a Spring Annotation this class will recieve HTTP calls (like /ping)
// the return value will go directly as repsonse(text/JSON)

//WHY not @Controller .@controller is used for web pages(HTML views). @RestController is used for API's(JSON/text) so for backend services @Restcontroller is best

//Benefits is less code ,Auto corrects response to Json/text and no need to write extra "response body" logic.

public class LoadTestController {

    @GetMapping("/ping") //@GetMapping tells spring this method runs for HTTP GET requests
    //This connect the URL to the method
    public String ping() {
        return "OK";
    }

    @GetMapping("/ring")
    public int ring() {
    return 1;
}
//Return ResponseEntity (best when you want status codes)
@GetMapping("/zing")
public ResponseEntity<String> zing() {
    return ResponseEntity.status(HttpStatus.OK)
            .header("X-Test", "value")
            .body("not ok");
}
    @PostMapping("/echo")
    public MessageDto echo(@RequestBody MessageDto message) {
        return message;
    }
}

/* @PostMapping("/ping") → for POST

@PutMapping("/ping") → for PUT

@DeleteMapping("/ping") → for DELETE

@RequestMapping(method=GET, value="/ping") → older/longer way

Why @GetMapping is better?

Clean

Easy to read

Standard in modern Spring Boot*/