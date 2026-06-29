package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.dao.LearnerDao;
import com.dao.LearnerDaoHibernateImpl;
import com.model.TeacherAssignment;

/**
 * Servlet implementation class TeacherAssignmentServlet
 */
@WebServlet("/TeacherAssignmentServlet")
public class TeacherAssignmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	LearnerDao learnerDao= new LearnerDaoHibernateImpl();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TeacherAssignmentServlet() {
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
		
		Long teacherId = Long.parseLong(request.getParameter("teacherId"));
		Long classroomId = Long.parseLong(request.getParameter("classroomId"));
		Long subjectId = Long.parseLong(request.getParameter("subjectId"));

		learnerDao.assignTeacher(teacherId, classroomId, subjectId);
		
		out.printf("Assignment of %s has been  added successfully.",teacherId);
		response.sendRedirect("AssignServlet");

	}

}
