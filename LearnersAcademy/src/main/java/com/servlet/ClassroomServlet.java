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

/**
 * Servlet implementation class ClassroomServlet
 */
@WebServlet("/ClassroomServlet")
public class ClassroomServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	LearnerDao learnerDao = new LearnerDaoHibernateImpl();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ClassroomServlet() {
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
		
		String classroom_name= request.getParameter("classroom_name");
		
		Classroom classroom = new Classroom();
		classroom.setName(classroom_name);
		
		learnerDao.addClassroom(classroom);
//		
//		out.printf("Classroom%s has been  added successfully.", classroom);

		
		List<Classroom> classrooms = learnerDao.listOfClasses();
		request.setAttribute("classrooms", classrooms);
		
		out.printf("Class %s has been  added successfully.", classroom_name);
		request.getRequestDispatcher("add.jsp").include(request,response);
		
		
		
		
	}

}
