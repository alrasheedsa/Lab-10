package org.example.jobsystem.Service;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Model.JobApplicationModel;
import org.example.jobsystem.Model.JobPostModel;
import org.example.jobsystem.Model.UserModel;
import org.example.jobsystem.Repository.JobApplicationRepository;
import org.example.jobsystem.Repository.JobPostRepository;
import org.example.jobsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplicationModel> getAllJobApplication(){
        return jobApplicationRepository.findAll();
    }
    public Boolean applyForJob(Integer userId, Integer jobId){
        List<JobPostModel> jobs = jobPostRepository.findAll();
        List<UserModel> users = userRepository.findAll();

        for (UserModel u: users) {
            if (u.getId().equals(userId)) {
                if (u.getRole().equals("JOB_SEEKER")) {
                    for (JobPostModel j : jobs) {
                        if (j.getId().equals(jobId)) {
                            JobApplicationModel application = new JobApplicationModel();
                            application.setUserId(userId);
                            application.setJobPostId(jobId);

                            jobApplicationRepository.save(application);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }


    public Boolean withdrawJobApplication(Integer userId, Integer jobId){
        List<JobApplicationModel> applications = jobApplicationRepository.findAll();

        for (JobApplicationModel app : applications) {
            if (app.getUserId().equals(userId) && app.getJobPostId().equals(jobId)) {
                jobApplicationRepository.delete(app);
                return true;
            }
        }
        return false;
    }
}
