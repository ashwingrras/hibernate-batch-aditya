package org.example.normal_modal;

// tasks:
// 1. IOC
// 2. Beans
// 3. Container
// 4. Dependency Injection
public class UserService
{
    UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public UserService()
    {

    }

    public void addBook()
    {
        System.out.println("adding book");
    }

}
