package org.example.jobsystem.Repository;
import org.example.jobsystem.Model.JobPostModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobPostRepository extends JpaRepository<JobPostModel, Integer> {
}
