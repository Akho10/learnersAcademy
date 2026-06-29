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
import com.model.Teacher;

/**
 * Servlet implementation class TeacherServlet
 */
@WebServlet("/TeacherServlet")
public class TeacherServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	LearnerDao learnerDao = new LearnerDaoHibernateImpl();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TeacherServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String title= request.getParameter("title");
		String tFname= request.getParameter("tFname");
		String tLname= request.getParameter("tLname");
		
		Teacher t = new Teacher();
		t.setTitle(title);
		t.setFirstName(tFname);
		t.setLastName(tLname);
		
		learnerDao.saveTeacher(t);
		
		
		List<Teacher> teachers = learnerDao.listOfTeachers();
		request.setAttribute("teachers", teachers);
		
		out.printf("%s %s has been  added successfully.",title,tLname);
		request.getRequestDispatcher("add.jsp").include(request,response);
		
		
	
		
	}

}
