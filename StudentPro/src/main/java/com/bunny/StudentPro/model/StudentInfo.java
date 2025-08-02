package com.bunny.StudentPro.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component

@Entity
public class StudentInfo {

    @Id
    private int studId;
    private String studName;
    private String branch;
    private int phoneNo;
    private String address;
}
