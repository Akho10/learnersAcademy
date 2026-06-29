package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.dao.LearnerDao;
import com.dao.LearnerDaoHibernateImpl;
import com.model.Classroom;
import com.model.Student;
import com.model.Subject;
import com.model.Teacher;
import com.model.TeacherAssignment;

/**
 * Servlet implementation class ViewServlet
 */
@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	LearnerDao learnerDao = new LearnerDaoHibernateImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ViewServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<Student> students = learnerDao.listOfStudents();
		List<Classroom> classrooms = learnerDao.listOfClasses();
		List<Teacher> teachers = learnerDao.listOfTeachers();
		List<Subject> subjects = learnerDao.listOfSubjects();
		List<TeacherAssignment> assignments= learnerDao.assignmentList();

		request.setAttribute("students", students);
		request.setAttribute("classrooms", classrooms);
		request.setAttribute("teachers", teachers);
		request.setAttribute("subjects", subjects);
		request.setAttribute("assignments", assignments);

		request.getRequestDispatcher("viewStudent.jsp").include(request, response);

	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
