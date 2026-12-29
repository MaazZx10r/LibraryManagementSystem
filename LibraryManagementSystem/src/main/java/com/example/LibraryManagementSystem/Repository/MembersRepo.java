package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.Model.Members;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MembersRepo extends JpaRepository<Members,Integer> {
    Members findByUsername(String username);
}
