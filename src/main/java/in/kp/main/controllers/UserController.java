package in.kp.main.controllers;

import in.kp.main.dtos.UserDTO;
import in.kp.main.entities.JournalEntry;
import in.kp.main.entities.User;
import in.kp.main.services.UserServices;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserServices userServices;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/user-details")
    public ResponseEntity<UserDTO> getUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            User user = userServices.findByUserName(name);
            UserDTO userDTO = modelMapper.map(user, UserDTO.class);
            return new ResponseEntity<>(userDTO, HttpStatus.OK);
        } else {
            System.out.println("NO USER AVAILABLE");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete-user")
    public ResponseEntity<String> deleteUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            userServices.deleteUser(name);
            return new ResponseEntity<>("USER DELETED SUCCESSFULLY", HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>("USER WAS NOT DELETED SUCCESSFULLY :(", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update-user")
    public ResponseEntity<UserDTO> updateUserDetails(@RequestBody UserDTO updatedUser) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            UserDTO userDTO = userServices.updateUserDetails(updatedUser, name);
            return new ResponseEntity<>(userDTO, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
