package in.kp.main.services;

import in.kp.main.dtos.JournalEntryDTO;
import in.kp.main.dtos.UserDTO;
import in.kp.main.entities.JournalEntry;
import in.kp.main.entities.User;
import in.kp.main.repositories.JournalEntryRepository;

import java.util.Collections;

import in.kp.main.repositories.UserRepository;
import org.bson.types.ObjectId;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class JournalEntryServices {
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserServices userServices;

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public UserDTO insertNewEntryToUser(JournalEntryDTO entryDTO, String userName) {
        try {
            User user = userServices.findByUserName(userName);
            JournalEntry journalEntry = modelMapper.map(entryDTO, JournalEntry.class);
            journalEntry.setDate(new Date());
            JournalEntry savedJournalEntry = journalEntryRepository.save(journalEntry);
            user.getJournalEntriesList().add(savedJournalEntry);
            userRepository.save(user);
            return modelMapper.map(user, UserDTO.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public JournalEntryDTO getJournalEntryById(ObjectId id) {
        try {
            JournalEntry journalEntry = journalEntryRepository.findById(id).orElse(null);
            return modelMapper.map(journalEntry, JournalEntryDTO.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    //get all journal entries of all users only accessible for ADMIN
    public List<JournalEntryDTO> getAllEntries() {
        try {
            List<JournalEntry> journalEntryList = journalEntryRepository.findAll();
            return journalEntryList.stream().map(entry -> modelMapper.map(entry, JournalEntryDTO.class)).toList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return Collections.emptyList();
        }
    }

    @Transactional
    public boolean deleteEntryById(ObjectId id, String userName) {
        try {
            User user = userServices.findByUserName(userName);//get the user object to remove the entry from it.
            boolean removed = user.getJournalEntriesList().removeIf(entry -> entry.getId().equals(id));// removing that matching journal entry by id given by user
            if (removed) {
                userRepository.save(user); // updating the user object
                journalEntryRepository.deleteById(id); //deleting from journal entries collection.
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public JournalEntryDTO updateEntryById(ObjectId journalId, JournalEntry entry) {
        try {
            JournalEntry old = journalEntryRepository.findById(journalId).orElse(null);
            if (old == null) {
                return null;
            }
            old.setTitle(entry.getTitle());
            old.setDetails(entry.getDetails());
            old.setDate(old.getDate());
            JournalEntry savedJournalEntry = journalEntryRepository.save(old);
            return modelMapper.map(savedJournalEntry, JournalEntryDTO.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
