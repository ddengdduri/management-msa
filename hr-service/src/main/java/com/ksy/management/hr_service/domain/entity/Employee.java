package com.ksy.management.hr_service.domain.entity;

import java.time.LocalDate;

import com.ksy.management.domain.constant.Position;
import com.ksy.management.domain.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee extends BaseEntity {

    @Builder
    public Employee(Long userId, String employeeCode, Position position, Department department, boolean resigned) {
        this.userId = userId;
        this.employeeCode = employeeCode;
        this.position = position;
        this.department = department;
        this.resigned = resigned;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;
  
    @Column(name = "employee_code", nullable = false, unique = true)
    private String employeeCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "position", nullable = false)
    private Position position;


    // @OneToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "user_id", nullable = false)
    // private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "resigned", nullable = false)
    private boolean resigned;

    @Column(name = "resigned_date")
    private LocalDate resignedDate;

    public void resign() {
        this.resigned = true;
        this.resignedDate = LocalDate.now();
    }

    public boolean isResigned() {
        return this.resigned;
    }
}
