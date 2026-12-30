package sec.demo.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sec.demo.Model.Entity.LoginRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest loginRequest){

        return Map.of("","");

    }

}
