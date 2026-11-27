package com.example.resourceallocation.repository;
import com.example.resourceallocation.model.*;
import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface ResourceRepository extends JpaRepository<Resource,Long> {
 List<Resource> findByStatus(ResourceStatus status);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select r from Resource r where r.id=:id")
 Optional<Resource> findByIdForUpdate(@Param("id") Long id);
}
