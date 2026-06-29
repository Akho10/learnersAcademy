package com.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="assignment")
public class TeacherAssignment {

	@Id
	@GeneratedValue (strategy= GenerationType.IDENTITY)
	private long assignment_id;
	
	@ManyToOne (cascade=CascadeType.ALL)
	@JoinColumn(name="classroom_id")
	private Classroom classroom;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="subject_id")
	private Subject subject;
	
	@ManyToOne
	@JoinColumn(name="teacher_id")
	private Teacher teacher;

	public TeacherAssignment() {
		
	}
	
	public long getAssignment_id() {
		return assignment_id;
	}

	public void setAssignment_id(long assignment_id) {
		this.assignment_id = assignment_id;
	}

	public Classroom getClassroom() {
		return classroom;
	}

	public void setClassroom(Classroom classroom) {
		this.classroom = classroom;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}


	
	
}
