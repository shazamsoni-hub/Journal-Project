package in.kp.main.services;

import in.kp.main.dtos.UserDTO;
import in.kp.main.entities.User;
import in.kp.main.entities.enums.RoleTypes;
import in.kp.main.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j // get instance of logger by using @Slf4j annotation which work same and return logger instance : log
public class UserServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

// get the instance of logger by LoggerFactory class and getLogger() method this is only print log of this class because logger can attach to specific class or package
//    private static final Logger log = LoggerFactory.getLogger(UserServices.class);

    public UserDTO createNewUser(UserDTO userDTO) {
        try {
            User user = modelMapper.map(userDTO, User.class);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            User savedUser = userRepository.save(user);
            return modelMapper.map(savedUser, UserDTO.class);
        } catch (Exception e) {
            log.error("SOMETHING WENT WRONG , UNABLE TO INSERT NEW USER");
            return null;
        }
    }

    // only ADMIN can see all the users
    public List<UserDTO> getAllUsers() {
        try {
            List<User> allUsers = userRepository.findAll();
            if (!allUsers.isEmpty()) {
                return allUsers.stream().map(user -> modelMapper.map(user, UserDTO.class)).toList();
            } else {
                return Collections.emptyList();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public boolean deleteUser(String userName) {
        try {
            userRepository.deleteByUserName(userName);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public UserDTO updateUserDetails(UserDTO updateUser, String userName) {
        try {
            User olduser = userRepository.findByUserName(userName);
            olduser.setUserName(updateUser.getUserName());
            olduser.setPassword(passwordEncoder.encode(updateUser.getPassword()));
            olduser.setRoles(updateUser.getRoles());
            User savedUser = userRepository.save(olduser);
            return modelMapper.map(savedUser, UserDTO.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public User findByUserName(String userName) {
        User user = userRepository.findByUserName(userName);
        return user;
    }

    public UserDTO createNewAdmin(UserDTO userDTO) {
        try {
            User user = modelMapper.map(userDTO, User.class);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(List.of(RoleTypes.ADMIN));
            User savedUser = userRepository.save(user);
            return modelMapper.map(savedUser, UserDTO.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
