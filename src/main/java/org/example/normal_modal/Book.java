package org.example.normal_modal;

public class Book
{
    int id;
    String name;
    String author;

    // first way
    // constructor
    Book(int id, String name, String author)
    {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    Book()
    {

    }

    // second way
    // generate setter and getter


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
