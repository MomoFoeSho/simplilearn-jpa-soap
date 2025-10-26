package com.simplilearn.spring.service;

import java.util.GregorianCalendar;
import java.util.List;
import java.util.Optional;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;

import org.springframework.stereotype.Service;

import com.simplilearn.soap.User;
import com.simplilearn.spring.repository.UserRepository;

@Service
public class UserService {

    UserRepository repository;

    UserService(UserRepository repository){
        this.repository = repository;
    }

    public List<User> findAll(){

        /*
         * Business Logic
         */

        return repository.findAll().stream()
                         .map(UserService::mapUser)
                         .toList();
    }

    public User save(com.simplilearn.spring.model.User user){

        /*
         * Business Logic
         */

        validate(user);
        user.setStatus("A"); // default status

        repository.save(user);
        return mapUser(user);
    }

    public Optional<User> findByUsername(String username){

        return repository.findByUsernameIgnoreCase(username).map(UserService::mapUser);
    }


    public User update(com.simplilearn.spring.model.User user){

        /*
         * Business Logic
         */

        validate(user);

        var oldUser = repository.findById(user.getIdUser());

        user.setPassword(oldUser.get().getPassword()); // keep old password
        user.setStatus(oldUser.get().getStatus()); // keep old status

        repository.save(user);

        return mapUser(user);
    }

    public void delete(int id){

        /*
         * Business Logic
         */

        repository.deleteById(id);
    }

    static User mapUser(com.simplilearn.spring.model.User u) {

        User user = new User();

        user.setIdUser(u.getIdUser());
        user.setFirstName(u.getFirstName());
        user.setLastName(u.getLastName());
        user.setUsername(u.getUsername());
        user.setPassword(u.getPassword());

        GregorianCalendar cal = new GregorianCalendar();
        cal.setTime(u.getBirthDate());

        try {
            user.setBirth(DatatypeFactory.newInstance().newXMLGregorianCalendar(cal));
        } catch (DatatypeConfigurationException ex) {
            ex.printStackTrace();
        }
        user.setStatus(u.getStatus());

        return user;
    }


    private void validate(com.simplilearn.spring.model.User user) {
        // validate user data
        if (user.getUsername() == null || user.getUsername().isEmpty() ||
            user.getFirstName() == null || user.getFirstName().isEmpty()  ||
            user.getLastName() == null || user.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Invalid user data");
        }

    }
}