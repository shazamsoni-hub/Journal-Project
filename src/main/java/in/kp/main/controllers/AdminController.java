package in.kp.main.controllers;

import in.kp.main.dtos.JournalEntryDTO;
import in.kp.main.dtos.UserDTO;
import in.kp.main.entities.User;
import in.kp.main.entities.enums.RoleTypes;
import in.kp.main.services.JournalEntryServices;
import in.kp.main.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserServices userServices;

    @Autowired
    private JournalEntryServices journalEntryServices;

    // only ADMIN can see all the users
    @GetMapping("/all-users")
    public ResponseEntity<List<UserDTO>> getAllUsersDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            List<UserDTO> allUsers = userServices.getAllUsers();
            if (allUsers != null && !allUsers.isEmpty()) {
                return new ResponseEntity<>(allUsers, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }


    //get all journal entries of all users only accessible for ADMIN
    @GetMapping("/all-entries")
    public ResponseEntity<List<JournalEntryDTO>> getAllJournalEntries() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            List<JournalEntryDTO> allEntries = journalEntryServices.getAllEntries();
            if (!allEntries.isEmpty()) {
                return new ResponseEntity<>(allEntries, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("/create-admin")
    public ResponseEntity<UserDTO> createNewAdmin(@RequestBody UserDTO userDTO) {
        UserDTO newAdmin = userServices.createNewAdmin(userDTO);
        if (newAdmin != null) {
            return new ResponseEntity<>(newAdmin, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
