package org.example.jobsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jobsystem.Api.ApiResponse;
import org.example.jobsystem.Model.UserModel;
import org.example.jobsystem.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {
    private final UserService userService;

    @GetMapping("/get-users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add-new-user")
    public ResponseEntity<?> addUser(@RequestBody @Valid UserModel userModel, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        userService.addUser(userModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add new user"));
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid UserModel userModel, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = userService.updateUser(id, userModel);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update user"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find user"));
    }

    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean isDeleted = userService.deleteUser(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete user"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find user"));
    }

}
