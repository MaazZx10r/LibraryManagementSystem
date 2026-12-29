package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Model.BorrowRecord;
import com.example.LibraryManagementSystem.Model.Library;
import com.example.LibraryManagementSystem.Model.Members;
import com.example.LibraryManagementSystem.Repository.BookrecordRepo;
import com.example.LibraryManagementSystem.Repository.LibraryRepository;
import com.example.LibraryManagementSystem.Repository.MembersRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
public class BorrowRecordService {
    @Autowired
    private BookrecordRepo repo;
    @Autowired
    private LibraryRepository librepo;
    @Autowired
    private MembersRepo memrepo;

    //// For Borrowing The Book
    @Transactional
    public void Borrow(int bookId, int membersId) {
      Library book =  librepo.findById(bookId).orElseThrow(()->new ResponseStatusException(
              HttpStatus.NOT_FOUND,"Book Not Found"
      ));
         Members members = memrepo.findById(membersId).orElseThrow(()->new ResponseStatusException(
                 HttpStatus.NOT_FOUND,"Member Not Found"
         ));
         if(!book.isAvailable()){
             throw new ResponseStatusException(HttpStatus.CONFLICT,"Book Already Borrowed");
         }
        BorrowRecord record = new BorrowRecord();
        record.setMembers(members);
        record.setBook(book);
        record.setBorrowDate(LocalDate.now());
        record.setReturnBookDate(null);
        book.setAvailable(false);
        librepo.save(book);
        repo.save(record);
    }
    //// For Returing the book

    public void ReturnBook(int bookId) {
BorrowRecord record = repo.findById(bookId).orElseThrow(()->new ResponseStatusException(
        HttpStatus.NOT_FOUND,"Borrow Record Not Found"
));
if(record.getReturnBookDate()!=null){
    throw new ResponseStatusException(HttpStatus.CONFLICT, "Book Already  Returned");
}
Library book = record.getBook();

book.setAvailable(true);
record.setReturnBookDate(LocalDate.now());

librepo.save(book);
repo.save(record);
    }
}
