package org.example.jobsystem.Repository;
import org.example.jobsystem.Model.JobApplicationModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplicationModel, Integer> {
}
