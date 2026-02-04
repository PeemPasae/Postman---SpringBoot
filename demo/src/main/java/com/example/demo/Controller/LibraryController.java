package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Book;

@RestController
public class LibraryController {

    private List<Book> books = new ArrayList<>();

    // ข้อมูลตั้งต้น
    public LibraryController() {
        books.add(new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald"));
        books.add(new Book(2L, "Harry Potter", "J.K. Rowling"));
        books.add(new Book(3L, "Spring Boot in Action", "Craig Walls"));
    }

    @GetMapping("/")
    public String home() {
        return "Library API is running";
    }

    // GET: ดูหนังสือทั้งหมด
    @GetMapping("/books")
    public List<Book> getBooks() {
        return books;
    }

    // POST: เพิ่มหนังสือ
    @PostMapping("/books")
    public List<Book> addBooks(@RequestBody List<Book> newBooks) {
        books.addAll(newBooks);
        return books;
    }


    // DELETE: ลบหนังสือตาม id
    @DeleteMapping("/books/{id}")
    public String deleteBooksById(@PathVariable Long id) {

        int beforeSize = books.size();

        books.removeIf(book -> book.getId().equals(id));

        int afterSize = books.size();
        int deletedCount = beforeSize - afterSize;

        if (deletedCount > 0) {
            return "Deleted " + deletedCount + " book(s) with id " + id;
        } else {
            return "No book found with id " + id;
        }
    }
}
