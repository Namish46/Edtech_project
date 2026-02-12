package com.edutech.Edutech_backend.repository;

import com.edutech.Edutech_backend.entity.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByClassName(String className);

    List<Material> findByClassNameAndSubjectName(String className, String subjectName);

    List<Material> findByDisplayNameContainingIgnoreCase(String fileName);

}
