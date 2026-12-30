package sec.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import sec.demo.Services.UserService;
import sec.demo.Model.Entity.UserSec;

@AllArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserSec> createUser(@RequestBody UserSec entity) {

        return ResponseEntity.created(null).body(userService.saveUser(entity));

    }

    @PutMapping("/update/id/{id}")
    public ResponseEntity<UserSec> updateUser(@PathVariable Long id, @RequestBody UserSec entity) {

        return ResponseEntity.created(null).body(userService.UpdateUser(id, entity));

    }

}
