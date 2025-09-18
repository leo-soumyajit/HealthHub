package com.soumyajit.healthhub.Controller;

import com.soumyajit.healthhub.Advices.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @GetMapping("/ping")
    public ResponseEntity<ApiResponse<String>> sayHi(){
        ApiResponse apiResponse = new ApiResponse("Hello from Server");
        return ResponseEntity.ok(apiResponse);
    }

}
