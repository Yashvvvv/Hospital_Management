package com.itproject.HospitalManagement.repository;

import com.itproject.HospitalManagement.dto.BloodGroupCountResponseEntity;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    //Java Query Methods - These methods are implemented by Spring Data JPA at runtime
    Patient findByName(String name);


    List<Patient> findByDateOfBirthOrEmail(LocalDate dateOfBirth, String email);


    /**
     * Step 2: Finds all patients of a specific gender.
     * @param gender The gender to search for (e.g., "Male", "Female").
     * @return A list of patients matching the gender.
     */
    List<Patient> findByGender(String gender);

    /**
     * Step 3: Finds patients whose name contains the given string, ignoring case.
     * @param name The substring to search for in the patient's name.
     * @return A list of patients with matching names.
     */
    List<Patient> findByNameContainingIgnoreCase(String name);

    /**
     * Step 4: Finds all patients born between two dates.
     * @param startDate The start of the date range.
     * @param endDate The end of the date range.
     * @return A list of patients born within the specified period.
     */
    List<Patient> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate);

    /**
     * Step 5: Finds all patients and orders them by name in ascending order.
     * @return A sorted list of all patients.
     */
    List<Patient> findByOrderByNameAsc();


    //JPQL Queries
    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupTypeEnum bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.dateOfBirth > :date")
    List<Patient> findByBornAfterDate(@Param("date") LocalDate dateOfBirth);


    //Using DTO Projection for custom response class - BloodGroupCountResponseEntity
    //Only JPQL supports Projection queries not Native SQL
    @Query("SELECT new com.itproject.HospitalManagement.dto.BloodGroupCountResponseEntity (p.bloodGroup, COUNT(p)) FROM Patient p GROUP BY p.bloodGroup")
    //List<Object[]> countEachByBloodGroupType();      //Without using DTO Projection
    List<BloodGroupCountResponseEntity> countEachByBloodGroupType();


    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query(value = "SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointments();


    //Native SQL Query
    @Query(value = "SELECT * FROM patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);
}
