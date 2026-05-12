package org.example.jobsystem.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPostModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 5,max = 30,message ="Title should by between 5-30 letter only" )
    private String title;


    @Column(columnDefinition = "varchar(255) not null")
    @NotEmpty(message = "Description cannot be empty")
    @Size(max = 255, message = "Description must have 255 letter maximum")
    private String description;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Location cannot be null")
    @Size(max = 30, message = "Location must have maximum 30 letter")
    private String location;

    @Column(columnDefinition = "int not null")
    @PositiveOrZero(message = "Salary must be positive or zero number")
    @NotNull(message = "Salary cannot be null")
    private Integer salary;


    @Column(columnDefinition = "date not null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Posting date cannot be null")
    private LocalDate postingDate;
}
