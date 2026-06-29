package com.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="classroom")
public class Classroom {

	@Id
	@GeneratedValue (strategy= GenerationType.IDENTITY)
	private long id;
	
	@Column(name="name",nullable=false)
	private String name;
	
	//students
	@OneToMany (mappedBy="classroom",cascade=CascadeType.ALL)
	private List<Student> students = new ArrayList<>();

	@ManyToMany 
	@JoinTable(
			name="class_subject"	,
			joinColumns=@JoinColumn(name="class_id"),
			inverseJoinColumns=@JoinColumn(name="subject_id")
				)
	private List<Subject> subjects = new ArrayList<>();
	
	@OneToMany(mappedBy="classroom")
	private List<TeacherAssignment> assignments = new ArrayList<>();
	
	
	public Classroom() {
		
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


	public List<Student> getStudents() {
		return students;
	}


	public void setStudents(List<Student> students) {
		this.students = students;
	}


	public List<Subject> getSubjects() {
		return subjects;
	}


	public void setSubjects(List<Subject> subjects) {
		this.subjects = subjects;
	}


	public List<TeacherAssignment> getAssignments() {
		return assignments;
	}


	public void setAssignments(List<TeacherAssignment> assignments) {
		this.assignments = assignments;
	}

	
	
	
}
