package in.kp.main.entities;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "journalentries")
//@Getter
//@Setter
//@ToString
//@EqualsAndHashCode
//@RequiredArgsConstructor

// this @Data annotation contains all the above annotations in there.
@Data

//@NoArgsConstructor
//@AllArgsConstructor

public class JournalEntry {

    @Id
    private ObjectId id;
    private String title;
    private String details;
    private Date date;
}

/*
=> Lombok (actually called Project Lombok) is a Java library that helps you reduce boilerplate code (repetitive code) in your classes by using annotations.

=> Instead of writing getters, setters, constructors, toString(), etc. manually, Lombok generates them automatically at compile time.

=> Why Lombok is used (Advantages)
    -> Saves time
    -> Makes code clean & readable
    -> Reduces boilerplate code (no more 100 lines for simple POJO)
    -> Improves productivity in frameworks like Spring Boot

=> Important Notes :
    -> Works at compile-time, not runtime
    -> Requires IDE plugin (IntelliJ/Eclipse)
    -> Needs Lombok dependency in Maven/Gradle
    -> Sometimes causes confusion in debugging (because code is generated)

=> When to Use Lombok? :
    -> Spring Boot projects
    -> DTO / Entity classes
    -> Large projects with repetitive code

    => Avoid when:
        -> You want full control over methods
        -> Team is not familiar with Lombok

Annotations :
=> @Getter and @Setter : Automatically generates getter and setter methods. | Getter → public and Setter → private (for security)
=> @ToString : Generates toString() method automatically | @ToString(exclude = "password") : Sensitive data won't be printed
=> EqualsAndHashCode : Generates equals() and hashCode() methods
=> @NoArgsConstructor : Creates constructor with no parameters | @NoArgsConstructor(force = true) : Initializes final fields with default values
=> @AllArgsConstructor : Creates constructor with all fields
=> @RequiredArgsConstructor : Creates constructor only for: final fields and @NonNull fields
=> @Data (Most Popular) : Combination of: @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor
=> @NonNull : Adds null check automatically, used on fields, If null → throws NullPointerException
*/