package in.kp.main.controllers;

import in.kp.main.dtos.UserDTO;
import in.kp.main.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserServices userServices;

    @PostMapping("/create-user")
    public ResponseEntity<UserDTO> createNewUser(@RequestBody @Valid UserDTO userDTO) {
        UserDTO newUserDTO = userServices.createNewUser(userDTO);
        if (newUserDTO != null) {
            System.out.println("SUCCESSFULLY INSERTED THE NEW USER :)");
            return new ResponseEntity<>(newUserDTO, HttpStatus.CREATED);
        } else {
            System.out.println("NEW USER WAS NOT INSERTED SUCCESSFULLY :(");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
