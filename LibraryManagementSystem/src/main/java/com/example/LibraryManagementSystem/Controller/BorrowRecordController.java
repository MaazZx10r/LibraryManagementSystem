package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Model.BorrowRecord;
import com.example.LibraryManagementSystem.Model.Library;
import com.example.LibraryManagementSystem.Model.Members;
import com.example.LibraryManagementSystem.Service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BorrowRecordController {
   @Autowired
    private BorrowRecordService service;

   //// For Borrowing the book
@PostMapping("/Borrow")
   public ResponseEntity<String> Borrow(@RequestParam ("bookId") int bookId , @RequestParam ("membersId") int membersId){
service.Borrow(bookId,membersId);
return ResponseEntity.ok("Borrowed Book Successfully");


   }
   /// For Returning the book
   @PostMapping("/returnbook")
   public ResponseEntity<String> ReturnBook(@RequestParam ("bookId") int bookId){
    service.ReturnBook(bookId);
    return ResponseEntity.ok("Book Returned Successfully");
   }

}
