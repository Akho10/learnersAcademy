package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.model.Subject;
import com.model.Teacher;
import com.dao.LearnerDaoHibernateImpl;
import com.dao.LearnerDao;
import com.model.Classroom;

/**
 * Servlet implementation class AddServlet
 */
@WebServlet("/AddServlet")
public class AddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	LearnerDao learnerDao = new LearnerDaoHibernateImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AddServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String firstName = request.getParameter("fname");
		String lastName = request.getParameter("lname");
		String className = request.getParameter("className");
		String title = request.getParameter("title");
		String tfName = request.getParameter("tFname");
		String tLastName = request.getParameter("tLname");

		String subName = request.getParameter("subName");
		// if class name already exists add student to that class
		// if it doesnt create new class
//
		Student s = new Student();
		s.setFirstName(firstName);
		s.setLastName(lastName);
//
		Classroom c = new Classroom();
		c.setName(className);

		c.getStudents().add(s);
//		s.setGrade(c);

		Teacher t = new Teacher();
		t.setTitle(title);
		t.setFirstName(tfName);
		t.setLastName(tLastName);

		//s.getTeachers().add(t);
//		t.getStudents().add(s);
//
//		//c.getTeachers().add(t);
//		t.getClasses().add(c);
//
//		Subject subj = new Subject();
//		subj.setName(subName);
//
//		subj.getTeachers().add(t);
//		t.getSubjects().add(subj);
//
//		subj.getClasses().add(c);
//		c.getSubjects().add(subj);
//
//		subj.getStudents().add(s);
		//s.getSubjects().add(subj);

//		learnerDao.addStudent(s);
//		out.printf("Student %s has been successfully saved.", firstName);

		List<Classroom> classes = learnerDao.listOfClasses();
		if (classes != null && !classes.isEmpty()) {
			for (Classroom cls : classes) {
				out.println(cls.getName());
			}

		}
//		Classroom existingClass = learnerDao.findClassByName(className);
//
//		if (existingClass == null) {
//			existingClass = new Classroom();
//			existingClass.setName(className);
//		}
//
//		s.setGrade(existingClass);
//		existingClass.getStudents().add(s);

	}

}
