package org.example.jobsystem.Service;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Model.JobPostModel;
import org.example.jobsystem.Model.UserModel;
import org.example.jobsystem.Repository.JobPostRepository;
import org.example.jobsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobPostModel> getAllJobPost(){
        return jobPostRepository.findAll();
    }

    public Boolean addJobPost(Integer userId, JobPostModel jobPostModel) {
        List<UserModel> users = userRepository.findAll();

        for (UserModel u : users) {
            if (u.getId().equals(userId)) {
                if (u.getRole().equals("EMPLOYER")) {
                    jobPostRepository.save(jobPostModel);
                    return true;
                }
            }
        }return false;
    }

    public Boolean updateJobPost(Integer userId, Integer jobId, JobPostModel jobPostModel) {
        List<JobPostModel> jobs = jobPostRepository.findAll();
        List<UserModel> users = userRepository.findAll();

        for (UserModel u: users){
            if(u.getId().equals(userId)){
                if(u.getRole().equalsIgnoreCase("EMPLOYER")) {
                    for (JobPostModel j : jobs) {
                        if (j.getId().equals(jobId)) {
                            j.setTitle(jobPostModel.getTitle());
                            j.setDescription(jobPostModel.getDescription());
                            j.setLocation(jobPostModel.getLocation());
                            j.setSalary(jobPostModel.getSalary());
                            j.setPostingDate(jobPostModel.getPostingDate());

                            jobPostRepository.save(j);
                            return true;
                        }
                    }
                }
            }
        } return false;
    }

    public Boolean deleteJobPost(Integer userId, Integer jobId){
        List<JobPostModel> jobs = jobPostRepository.findAll();
        List<UserModel> users = userRepository.findAll();

        for (UserModel u: users){
            if(u.getId().equals(userId)){
                if(u.getRole().equalsIgnoreCase("EMPLOYER")) {
                    for (JobPostModel j : jobs) {
                        if (j.getId().equals(jobId)) {
                            jobPostRepository.delete(j);
                            return true;
                        }
                    }
                }
            }
        } return false;
    }

}
