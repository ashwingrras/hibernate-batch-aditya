package org.example.normal_modal;

public class MainClass
{
    public static void main(String[] args)
    {
        // constructor
        Book book1 = new Book(1, "Java", "John Doe");
        System.out.println(book1.name);
        // setter and getter
        Book book2 = new Book();
        book2.setName("Python");
        System.out.println(book2.getName());
        // field / property
        Book book3 = new Book();
        book3.name = "C++";
        System.out.println(book3.getName());

        UserService userService = new UserService();
        userService.addBook();


    }
}
