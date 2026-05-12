package org.example.jobsystem.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "role IN ('JOB_SEEKER', 'EMPLOYER')")
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, message = "Name must be greater than 5 char")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Name must have letters only")
    private String name;

    @Column(columnDefinition = "varchar(40) unique")
    @Email(message = "Email must be valid format")
    private String email;


    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Password cannot be empty")
    @Size(min = 8, max = 30, message = "Password must be between 8-30 char")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,30}$", message = "Enter Strong Password")
    private String password;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Age cannot be null")
    @Positive(message = "Age can be positive numbers only")
    @Min(21)
    private Integer age;

    @Column(columnDefinition = "varchar(10) not null")
    @NotEmpty(message = "Role must be not empty")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Role must be JOB_SEEKER or EMPLOYER only")
    private String role;
}
