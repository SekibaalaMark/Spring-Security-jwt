package cit.practice.spring.security.loan;


import cit.practice.spring.security.book.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    boolean existsByBookAndReturnDateIsNull(Book book);
}

