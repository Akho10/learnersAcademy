package com.dao;

import java.util.List;

import com.model.Subject;
import com.model.Teacher;
import com.model.TeacherAssignment;
import com.model.Classroom;
import com.model.Student;

public interface LearnerDao {

	public Student addStudent(Student student);
	public List<Student> listOfStudents();
	
	
	
	public Classroom addClassroom(Classroom classroom);
	public List<Classroom> listOfClasses();
	public Classroom findClassByName(String className);
	public void assignSubjectToClassroom(Long classroomId, Long subjectId);
	
	public Subject addSubject(Subject subject);
	public List<Subject> listOfSubjects();
	public Subject  findSubjectByName(String subjectName);

	
	public Teacher saveTeacher(Teacher teacher);
	public List<Teacher> listOfTeachers();
	
	public void assignTeacher(Long teacherId, Long classroomId,Long subjectId);
	List<TeacherAssignment> assignmentList();
	

	
	//assign teacher to a class and subjects
	
	//assign student to class and subjects
	
}
