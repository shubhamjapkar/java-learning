package com.example.springboot.allController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;


@RestController
class UserController {

    @Autowired
    private UserService userService;
}

@Service
class UserService {

    @Autowired
    private UserRepository userRepository;
}

@Repository
class UserRepository {
    public String name() {
       return "shubham";
    }
}

public class AllController extends UserRepository {
}

//There is no such difference between these just difference is
//@Repository provides exception translation.
//For example, if a database throws a vendor-specific exception (such as a JDBC or Hibernate exception), Spring can convert it into a DataAccessException, making exception handling more consistent.