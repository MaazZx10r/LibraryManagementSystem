package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.Model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookrecordRepo extends JpaRepository<BorrowRecord,Integer> {
}
