package in.kp.main.services;

import in.kp.main.dtos.JournalEntryDTO;
import in.kp.main.dtos.UserDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class UserServicesTests {

    @Autowired
    private UserServices userServices;

    @Test
    public void TestgetAllUsers() {
        List<UserDTO> allUsers = userServices.getAllUsers();
        for (UserDTO userDTO : allUsers) {
            System.out.println("USERNAME : " + userDTO.getUserName());
            System.out.println("ROLES : " + Arrays.toString(userDTO.getRoles().toArray()));
            System.out.println("JOURNAL ENTRIES : ");
            for (JournalEntryDTO journalEntryDTO : userDTO.getJournalEntriesList()) {
                System.out.println("\t TITLE : " + journalEntryDTO.getTitle());
                System.out.println("\t DETAILS : " + journalEntryDTO.getDetails());
                System.out.println("\t DATE : " + journalEntryDTO.getDate() + ",");
                System.out.println("\t -----------------------------------------");
            }
            System.out.println();
        }
    }


    @ParameterizedTest
//    @CsvSource({
//            "karan soni",
//            "admin",
//            "sanjay soni"
//    })
    @ValueSource(strings = {
            "karan soni",
            "admin",
            "sanjay soni"
    })
    public void testfindByUserName1(String name) {
        Assertions.assertNotNull(userServices.findByUserName(name), "failed for : " + name);
    }

    @ParameterizedTest
    @ArgumentsSource(ArgumentProviderImpl.class)
    public void testfindByUserName2(String name) {
        Assertions.assertNotNull(userServices.findByUserName(name), "failed for : " + name);
    }


}
