package com.simplilearn.spring.endpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.simplilearn.soap.CreateUserRequest;
import com.simplilearn.soap.CreateUserResponse;
import com.simplilearn.soap.DeleteUserRequest;
import com.simplilearn.soap.DeleteUserResponse;
import com.simplilearn.soap.GetUserRequest;
import com.simplilearn.soap.GetUserResponse;
import com.simplilearn.soap.GetUsersRequest;
import com.simplilearn.soap.GetUsersResponse;
import com.simplilearn.soap.UpdateUserRequest;
import com.simplilearn.soap.UpdateUserResponse;
import com.simplilearn.spring.model.User;
import com.simplilearn.spring.service.UserService;

@Endpoint
public class UserEndPoint {

    final Logger logger = LoggerFactory.getLogger(UserEndPoint.class);

    static final String NAMESPACE_URI = "http://simplilearn.com/soap";

    UserService service;

    UserEndPoint(UserService service){
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getUserRequest")
    @ResponsePayload
    GetUserResponse getUser(@RequestPayload GetUserRequest request) {

        logger.debug("getUserRequest: {}", request.getUsername());

        GetUserResponse response = new GetUserResponse();
        response.setUser(this.service.findByUsername(request.getUsername()).orElse(null));

        logger.debug("getUserResponse: {}", response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getUsersRequest")
    @ResponsePayload
    GetUsersResponse getUsers(@RequestPayload GetUsersRequest request) {

        logger.debug("getUsersRequest");

        GetUsersResponse response = new GetUsersResponse();
        response.getUsers().addAll(this.service.findAll());

        logger.debug("getUsersResponse: {}", response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createUserRequest")
    @ResponsePayload
    CreateUserResponse createUser(@RequestPayload CreateUserRequest request) {

        logger.debug("createUserRequest: {}", this.createUserBean(request));

        CreateUserResponse response = new CreateUserResponse();
        response.setUser(this.service.save(this.createUserBean(request)));

        logger.debug("createUserResponse: {}", response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateUserRequest")
    @ResponsePayload
    UpdateUserResponse updateUser(@RequestPayload UpdateUserRequest request) {

        logger.debug("createUserRequest: {}", this.createUserBean(request));

        UpdateUserResponse response = new UpdateUserResponse();
        response.setUser(this.service.update(this.createUserBean(request)));

        logger.debug("updateUserResponse: {}", response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteUserRequest")
    @ResponsePayload
    DeleteUserResponse deleteUser(@RequestPayload DeleteUserRequest request) {

        logger.debug("deleteUserRequest: {}", request.getIdUser());

        this.service.delete(request.getIdUser());

        return new DeleteUserResponse();
    }

    private User createUserBean(CreateUserRequest req) {

        User user = new User();

        user.setUsername(req.getUsername());
        user.setPassword(req.getPassword());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setBirthDate(req.getBirth().toGregorianCalendar().getTime());
        user.setStatus("A");

        return user;
    }

    private User createUserBean(UpdateUserRequest req) {

        User user = new User();

        user.setUsername(req.getUsername());
        user.setIdUser(req.getIdUser());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setBirthDate(req.getBirth().toGregorianCalendar().getTime());
        user.setStatus("");

        return user;
    }
}