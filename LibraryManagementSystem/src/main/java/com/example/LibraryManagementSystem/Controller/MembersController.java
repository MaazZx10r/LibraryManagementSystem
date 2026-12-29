package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Model.Members;
import com.example.LibraryManagementSystem.Service.MembersService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MembersController {
    @Autowired
    MembersService service;
    @PostMapping("/register")
    public ResponseEntity<Members> register(@Valid  @RequestBody Members members){
        return new ResponseEntity<>(service.register(members), HttpStatus.ACCEPTED);
    }
    @GetMapping("members")
    public ResponseEntity<List<Members>> members(){
        return ResponseEntity.ok(service.members());
    }
@GetMapping("/member/{id}")
    public ResponseEntity<Members> getById(@PathVariable("id") int id){
        Members members = service.getById(id);
        if (members!=null){
            return new ResponseEntity<>(members,HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    //// jwt step2
    @PostMapping("/login")
    public String login(@RequestBody Members members){
        return service.verify(members);
    }
@DeleteMapping("/deleteMember/{id}")
    public ResponseEntity<String> DeleteById(@PathVariable("id") int id){
Members members = service.getById(id);
if (members!=null){
    service.DeleteById(id);
    return ResponseEntity.ok("Deleted Successfully");
}else {
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

    }
}
