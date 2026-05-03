package in.kp.main.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.bson.types.ObjectId;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JournalEntryDTO {
    @JsonIgnore
    private ObjectId id;

    @NotBlank(message = "TITLE CAN NOT BE NULL,EMPTY OR BLACK")
    private String title;

    @NotBlank(message = "DETAILS CAN NOT BE NULL,EMPTY OR BLACK")
    private String details;

    private Date date;
}
