package com.ms.backend.repositories;

import com.ms.backend.entities.EmailOtp;
import com.ms.backend.entities.types.EmailOtpType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface EmailOtpRepository extends JpaRepository<EmailOtp, Long> {

    @Query("""
            SELECT E FROM EmailOtp AS E
            WHERE E.isUsed=false AND
            E.otp=:otp AND
            E.email=:email AND
            E.otpType=:otpType AND
            E.createdAt>=:beforeTime
            """)
    Optional<EmailOtp>findValidOtp(@Param("otp") Integer otp,
                                   @Param("email") String email,
                                   @Param("otpType") EmailOtpType otpType,
                                   @Param("beforeTime") LocalDateTime beforeTime);
}
