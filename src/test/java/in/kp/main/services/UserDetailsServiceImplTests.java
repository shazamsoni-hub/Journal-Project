package in.kp.main.services;

import in.kp.main.entities.User;
import in.kp.main.entities.enums.RoleTypes;
import in.kp.main.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.mockito.Mockito.*;

public class UserDetailsServiceImplTests {

    //@InjectMocks create the instance of the class who use this annotation and find the all Mocks and inject in that class
    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    public void initializeEssentials() {
        try {
            AutoCloseable autoCloseable = MockitoAnnotations.openMocks(this);
            autoCloseable.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @ParameterizedTest
    @ArgumentsSource(ArgumentProviderImpl.class)
    public void testLoadUserByUsername(String name) {
        when(userRepository.findByUserName(name)).thenReturn(User.builder().userName("sample").password("sample").roles(List.of(RoleTypes.USER)).build());
        UserDetails user = userDetailsService.loadUserByUsername(name);
        System.out.println("USERNAME : " + user.getUsername());
        System.out.println("PASSWORD : " + user.getPassword());
    }

}
