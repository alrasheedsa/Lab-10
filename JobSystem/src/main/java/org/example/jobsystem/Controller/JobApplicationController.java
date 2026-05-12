package org.example.jobsystem.Controller;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Api.ApiResponse;
import org.example.jobsystem.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/job-application")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get-all-applications")
    public ResponseEntity<?> getAllApplication(){
        return ResponseEntity.status(200).body(jobApplicationService.getAllJobApplication());
    }

    @PostMapping("/apply/{userId}/{jobId}")
    public ResponseEntity<?> applyForJob(@PathVariable Integer userId, @PathVariable Integer jobId){
        Boolean isApplied = jobApplicationService.applyForJob(userId, jobId);

        if(isApplied){
            return ResponseEntity.status(200).body(new ApiResponse("Success Applied for job"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't apply"));
    }

    @DeleteMapping("/withdraw-application/{userId}/{jobId}")
    public ResponseEntity<?> withdrawApplication(@PathVariable Integer userId, @PathVariable Integer jobId){
        Boolean isDeleted = jobApplicationService.withdrawJobApplication(userId,jobId);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success withdraw application"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't withdraw application"));
    }

}
