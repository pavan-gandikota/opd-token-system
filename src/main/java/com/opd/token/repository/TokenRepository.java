package com.opd.token.repository;



import com.opd.token.model.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    List<Token> findByTimeSlotId(Long slotId);
    List<Token> findByPatientTypeAndIsActiveTrue(String patientType);
    List<Token> findByIsActiveTrue();
}
