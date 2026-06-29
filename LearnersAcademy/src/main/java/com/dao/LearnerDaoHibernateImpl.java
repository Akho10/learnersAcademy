package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.model.Classroom;
import com.model.Student;
import com.model.Subject;
import com.model.Teacher;
import com.model.TeacherAssignment;
import com.util.HibernateUtil;

public class LearnerDaoHibernateImpl implements LearnerDao {

	@Override
	public Student addStudent(Student student) {
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

//			session.persist(student.getClassroom());		
			session.merge(student);
//			session.persist(student.getSubjects());

			t.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return student;
	}

	@Override
	public List<Subject> listOfSubjects() {

		List<Subject> subjects;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			String hql = "SELECT s FROM Subject s JOIN FETCH s.classrooms"; // to fix lazy loading issue
			Query<Subject> query = session.createQuery(hql, Subject.class);
			subjects = query.getResultList();

		}
		return subjects;
	}

	@Override
	public List<Teacher> listOfTeachers() {

		List<Teacher> teachers = null;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			String hql = "FROM Teacher";
			Query<Teacher> query = session.createQuery(hql, Teacher.class);
			teachers = query.getResultList();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return teachers;
	}

	@Override
	public List<Classroom> listOfClasses() {

		List<Classroom> classes = null;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			String hql = "FROM Classroom";
			Query<Classroom> query = session.createQuery(hql, Classroom.class);
			classes = query.getResultList();

			t.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return classes;
	}

	@Override
	public List<Student> listOfStudents() {

		List<Student> students = null;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			String hql = "FROM Student";
			Query<Student> query = session.createQuery(hql, Student.class);
			students = query.getResultList();

			t.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return students;
	}

	@Override
	public Classroom findClassByName(String className) {

		Classroom existingClass = null;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			String hql = "FROM Classroom c WHERE c.name = :className";
			Query<Classroom> query = session.createQuery(hql, Classroom.class);
			query.setParameter("className", className);

			existingClass = query.uniqueResult();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return existingClass;
	}

	@Override
	public Teacher saveTeacher(Teacher teacher) {

		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			session.persist(teacher);

			t.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return teacher;
	}

	@Override
	public Classroom addClassroom(Classroom classroom) {
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			session.persist(classroom);

			t.commit();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return classroom;
	}

	@Override
	public Subject addSubject(Subject subject) {
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			session.persist(subject);

			t.commit();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return subject;
	}

	@Override
	public Subject findSubjectByName(String subjectName) {
		Subject existingSubj = null;

		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			String hql = "FROM Subject s WHERE s.name = :name";
			Query<Subject> query = session.createQuery(hql, Subject.class);
			query.setParameter("name", subjectName);
			existingSubj = query.uniqueResult();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return existingSubj;
	}

	@Override
	public void assignSubjectToClassroom(Long classroomId, Long subjectId) {
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			Classroom managedClassroom = session.get(Classroom.class, classroomId);
			Subject managedSubject = session.get(Subject.class, subjectId);

			managedClassroom.getSubjects().add(managedSubject);

			// session.merge(classroom);
			t.commit();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void assignTeacher(Long teacherId, Long classroomId, Long subjectId) {
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			Transaction t = session.beginTransaction();

			Teacher managedTeacher = session.get(Teacher.class, teacherId);
			Classroom managedClassroom = session.get(Classroom.class, classroomId);
			Subject managedSubject = session.get(Subject.class, subjectId);

			TeacherAssignment ta = new TeacherAssignment();
			ta.setTeacher(managedTeacher);
			ta.setClassroom(managedClassroom);
			ta.setSubject(managedSubject);

			session.persist(ta);

			// session.merge(classroom);
			t.commit();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<TeacherAssignment> assignmentList() {

		List<TeacherAssignment> assignments;
		try (Session session = HibernateUtil.getSessionfactory().openSession()) {

			String hql = "SELECT ta FROM TeacherAssignment ta " + "JOIN FETCH ta.teacher " + "JOIN FETCH ta.classroom "
					+ "JOIN FETCH ta.subject "; // to fix lazy loading issue
			Query<TeacherAssignment> query = session.createQuery(hql, TeacherAssignment.class);
			assignments = query.getResultList();

		}
		return assignments;
	}
}
