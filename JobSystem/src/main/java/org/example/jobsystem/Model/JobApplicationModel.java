package org.example.jobsystem.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobApplicationModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "User ID must be not null")
    @Positive(message = "User ID must be positive number")
    private Integer userId;


    @Column(columnDefinition = "int not null")
    @NotNull(message = "Job Post ID must be not null")
    @Positive(message = "Job Post ID must be positive number")
    private Integer jobPostId;
}
