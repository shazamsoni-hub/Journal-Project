package in.kp.main.controllers;

import in.kp.main.dtos.JournalEntryDTO;
import in.kp.main.dtos.UserDTO;
import in.kp.main.entities.JournalEntry;
import in.kp.main.entities.User;
import in.kp.main.entities.enums.RoleTypes;
import in.kp.main.repositories.UserRepository;
import in.kp.main.services.JournalEntryServices;

import in.kp.main.services.UserServices;
import org.bson.types.ObjectId;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Stream;

@RestController
@RequestMapping("/journal")
public class JournalController {

    @Autowired
    private JournalEntryServices journalEntryServices;

    @Autowired
    private UserServices userServices;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    //get all journal entries of a specific user
    @GetMapping("/my-entries")
    public ResponseEntity<List<JournalEntryDTO>> getAllJournalEntriesOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            User user = userServices.findByUserName(name);
            List<JournalEntry> allEntries = user.getJournalEntriesList();
            List<JournalEntryDTO> allJournalEntriesDTO = allEntries.stream().map(entry -> modelMapper.map(entry, JournalEntryDTO.class)).toList();
            if (!allJournalEntriesDTO.isEmpty()) {
                return new ResponseEntity<>(allJournalEntriesDTO, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    //add a new journal entry to a specific user
    @PostMapping("/my-entries/add-entry")
    public ResponseEntity<UserDTO> addJournalEntryToUser(@RequestBody JournalEntryDTO entryDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            if (entryDTO != null) {
                UserDTO userDTO = journalEntryServices.insertNewEntryToUser(entryDTO, name);
                return new ResponseEntity<>(userDTO, HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    //get specific journal entry
    @GetMapping("/my-entries/id/{journalId}")
    public ResponseEntity<List<JournalEntryDTO>> getJournalEntryById(@PathVariable ObjectId journalId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            User user = userServices.findByUserName(name);
            JournalEntryDTO journalEntryDTO = journalEntryServices.getJournalEntryById(journalId);
            List<JournalEntry> list = user.getJournalEntriesList().stream().filter(entry -> entry.getId().equals(journalId)).toList();
            List<JournalEntryDTO> journalEntryDTOList = list.stream().map(entry -> modelMapper.map(entry, JournalEntryDTO.class)).toList();
            if (!list.isEmpty()) {
                return new ResponseEntity<>(journalEntryDTOList, HttpStatus.OK);
            } else if (journalEntryDTO == null) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    //delete the journal entry
    @DeleteMapping("/my-entries/delete/id/{journalId}")
    public ResponseEntity<?> deleteJournalEntryOfUserById(@PathVariable ObjectId journalId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            boolean isDeleted = journalEntryServices.deleteEntryById(journalId, name);
            if (isDeleted) {
                return new ResponseEntity<>("JOURNAL ENTRY DELETED SUCCESSFULLY", HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    // updating the current journal entry
    @PutMapping("/my-entries/update/id/{journalId}")
    public ResponseEntity<JournalEntryDTO> updateJournalEntry(@RequestBody JournalEntry journalEntry, @PathVariable ObjectId journalId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        if (name != null) {
            User user = userServices.findByUserName(name);
            JournalEntryDTO journalEntryDTO = journalEntryServices.getJournalEntryById(journalId);
            List<JournalEntry> list = user.getJournalEntriesList().stream().filter(entry -> entry.getId().equals(journalId)).toList();
            if (!list.isEmpty()) {
                JournalEntryDTO savedJournalEntryDTO = journalEntryServices.updateEntryById(journalId, journalEntry);
                return new ResponseEntity<>(savedJournalEntryDTO, HttpStatus.OK);
            } else if (journalEntryDTO == null) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }
}
