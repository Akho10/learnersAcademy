package com.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="subject")
public class Subject {

	@Id
	@GeneratedValue (strategy= GenerationType.IDENTITY)
	private long id;
	
	@Column(name="subject_name",nullable=false,unique=true)
	private String name;
	
	//classes who take this subject
	@ManyToMany (mappedBy="subjects")
	private List<Classroom> classrooms = new ArrayList<>();
	
	@OneToMany(mappedBy="subject")
	private List<TeacherAssignment> assignments = new ArrayList<>();

	
	public Subject() {
		
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public List<Classroom> getClassrooms() {
		return classrooms;
	}


	public void setClassrooms(List<Classroom> classrooms) {
		this.classrooms = classrooms;
	}


	public List<TeacherAssignment> getAssignments() {
		return assignments;
	}


	public void setAssignments(List<TeacherAssignment> assignments) {
		this.assignments = assignments;
	}



	
}
