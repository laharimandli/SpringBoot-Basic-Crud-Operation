package com.bunny.StudentPro.repo;

import com.bunny.StudentPro.model.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<StudentInfo,Integer> {

    List<StudentInfo> findByStudNameContainingOrAddressContaining(String studName, String address);
}
