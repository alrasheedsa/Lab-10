package org.example.jobsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Api.ApiResponse;
import org.example.jobsystem.Model.JobPostModel;
import org.example.jobsystem.Service.JobPostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/JobPost")
public class JopPostController {

    private final JobPostService jobPostService;

    @GetMapping("/get-job-post")
    public ResponseEntity<?> getJobPost(){
        return ResponseEntity.status(200).body(jobPostService.getAllJobPost());
    }

    @PostMapping("/add-job-post/{userId}")
    public ResponseEntity<?> addJobPost(@PathVariable Integer userId, @RequestBody @Valid JobPostModel jobPostModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        Boolean isAdded = jobPostService.addJobPost(userId,jobPostModel);
        if(isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Success add new Job"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't add job post"));
    }

    @PutMapping("/update-jop-post/{userId}/{jobId}")
    public ResponseEntity<?> updateJopPost(@PathVariable Integer userId, @PathVariable Integer jobId, @RequestBody @Valid JobPostModel jobPostModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        Boolean idUpdated = jobPostService.updateJobPost(userId,jobId,jobPostModel);

        if(idUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Success update job post"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't update job"));
    }

    @DeleteMapping("/delete-job-post/{userId}/{jobId}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer userId, @PathVariable Integer jobId){
        Boolean isDeleted = jobPostService.deleteJobPost(userId, jobId);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete job post"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't delete job"));
    }


}
