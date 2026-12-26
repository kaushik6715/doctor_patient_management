```java
package com.example.doctorpatient.repository;

import com.example.doctorpatient.entity.Patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Find patient by user ID
    Optional<Patient> findByUserId(Long userId);

    // Find patient by phone number
    Optional<Patient> findByPhone(String phone);

    // Find patient by email address
    Optional<Patient> findByEmail(String email);

    // Find patient by email OR phone number
    Optional<Patient> findByEmailOrPhone(String email, String phone);

    // Find patient by full name
    Optional<Patient> findByFullName(String fullName);

}
```
