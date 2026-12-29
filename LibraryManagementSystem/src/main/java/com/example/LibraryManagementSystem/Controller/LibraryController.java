package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Model.Library;
import com.example.LibraryManagementSystem.Service.LibraryService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LibraryController {
    @Autowired
    LibraryService service;

    @GetMapping("/Books")
    public List<Library> Books(){
        return service.Book();
    }
    @GetMapping("/getBook/{id}")
    public Library getBook(@PathVariable("id") int id){
        return service.getBook(id);
    }
    @PostMapping("/Upload")
    public ResponseEntity<Library> Upload(@RequestBody Library library){
        return new ResponseEntity<>( service.Upload(library) ,HttpStatus.CREATED);
    }
    @GetMapping("/csrf")
    public CsrfToken getcsrf(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable("id") int id , @RequestBody Library library) {
        Library library1 = service.getBook(id);
        if (library1 != null) {
            service.update(id, library);
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No data Found", HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable ("id")int id){
       Library library = service.getBook(id);
        if (library!=null){
             service.delete(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
