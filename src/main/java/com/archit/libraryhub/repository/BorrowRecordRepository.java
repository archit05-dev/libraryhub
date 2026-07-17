package com.archit.libraryhub.repository;

import com.archit.libraryhub.entity.Book;
import com.archit.libraryhub.entity.BorrowRecord;
import com.archit.libraryhub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByUser(User user);

    List<BorrowRecord> findByReturnedFalse();

    Optional<BorrowRecord> findByUserAndBookAndReturnedFalse(User user, Book book);

    boolean existsByUserAndReturnedFalse(User user);

}