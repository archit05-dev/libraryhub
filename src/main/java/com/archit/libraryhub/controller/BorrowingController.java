package com.archit.libraryhub.controller;

import com.archit.libraryhub.dto.*;
import com.archit.libraryhub.service.BorrowingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/history")
    public List<BorrowHistoryResponse> getBorrowHistory() {
        return borrowingService.getBorrowHistory();
    }

    @GetMapping("/all")
    public List<AdminBorrowHistoryResponse> getAllBorrowRecords() {
        return borrowingService.getAllBorrowRecords();
    }
}
