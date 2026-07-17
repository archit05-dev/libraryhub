package com.archit.libraryhub.controller;

import com.archit.libraryhub.dto.BorrowBookResponse;
import com.archit.libraryhub.dto.BorrowRequest;
import com.archit.libraryhub.dto.ReturnBookResponse;
import com.archit.libraryhub.service.BorrowingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/borrow")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }


    @PostMapping
    public BorrowBookResponse borrowBook(@Valid @RequestBody BorrowRequest request) {
        return borrowingService.borrowBook(request);
    }

    @PostMapping("/return")
    public ReturnBookResponse returnBook(@Valid @RequestBody BorrowRequest request) {
        return borrowingService.returnBook(request);
    }
}
