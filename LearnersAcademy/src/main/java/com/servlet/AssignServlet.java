package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.dao.LearnerDao;
import com.dao.LearnerDaoHibernateImpl;
import com.model.Classroom;
import com.model.Subject;
import com.model.Teacher;

/**
 * Servlet implementation class AssignServlet
 */
@WebServlet("/AssignServlet")
public class AssignServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	LearnerDao learnerDao = new LearnerDaoHibernateImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AssignServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		List<Teacher> teachers = learnerDao.listOfTeachers();
		List<Classroom> classrooms = learnerDao.listOfClasses();
		List<Subject> subjects = learnerDao.listOfSubjects();

		request.setAttribute("teachers", teachers);
		request.setAttribute("classrooms", classrooms);
		request.setAttribute("subjects", subjects);

	
		request.getRequestDispatcher("assign.jsp").include(request, response);
	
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
