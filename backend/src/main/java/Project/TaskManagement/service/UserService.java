package Project.TaskManagement.service;

import Project.TaskManagement.dto.Response;
import Project.TaskManagement.dto.UserRequest;
import Project.TaskManagement.entity.User;

public interface UserService {

    Response<?> signUp(UserRequest userRequest);
    Response<?> login(UserRequest userRequest);
    User getCurrentLoggedInUser();
}
