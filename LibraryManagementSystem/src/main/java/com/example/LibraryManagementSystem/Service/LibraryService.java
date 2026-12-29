package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Model.Library;
import com.example.LibraryManagementSystem.Repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LibraryService {
    @Autowired
    LibraryRepository repo;


    public List<Library> Book() {
        return repo.findAll();
    }

    public Library Upload(Library library) {
        return repo.save(library);
    }

    public Library update(int id ,Library library) {
        Library existing = repo.findById(id).orElseThrow(()
                ->new ResponseStatusException(
                HttpStatus.NOT_FOUND,"Book not found"));
        existing.setBook(library.getBook());
        existing.setAuthor(library.getAuthor());
        return repo.save(existing);

    }

    public Library getBook(int id) {
        return repo.getReferenceById(id);
    }

    public void delete(int id) {
         repo.deleteById(id);
    }
}
