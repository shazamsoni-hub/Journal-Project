package in.kp.main.dtos;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import in.kp.main.entities.JournalEntry;
import in.kp.main.entities.enums.RoleTypes;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {

    @JsonIgnore
    private ObjectId id;

    @NotBlank(message = "USERNAME FIELD CAN NOT BE NOT NULL AND ITS TRIMMED LENGTH IS GREATER THAN ZERO")
    private String userName;

    @NotBlank(message = "PASSWORD CAN NOT BE NULL,EMPTY OR BLANK")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$", message = "Password must contain at least 1 uppercase, 1 lowercase, 1 digit, 1 special character and be at least 8 characters long")
    private String password;

    @NotEmpty(message = "Roles cannot be empty")
    @Size(min = 1, max = 2, message = "User must have 1 or 2 roles")
    private List<RoleTypes> roles = new ArrayList<>();

    private List<JournalEntryDTO> journalEntriesList = new ArrayList<>();
}
