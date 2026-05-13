package com.schoolmanagement.entity;

import java.util.jar.Attributes.Name;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="students")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	private Long StudentId;
	
	@Column(name="first_name" , nullable=false,length=50)
	private String firstName;
	
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;
    
    @Column(name = "enrollment_year", nullable = false)
    private Integer enrollmentYear;
	
	

}
