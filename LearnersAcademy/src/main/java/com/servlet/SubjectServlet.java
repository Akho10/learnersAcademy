package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.hibernate.Session;

import com.dao.LearnerDao;
import com.dao.LearnerDaoHibernateImpl;
import com.model.Classroom;
import com.model.Subject;
import com.util.HibernateUtil;

/**
 * Servlet implementation class SubjectServlet
 */
@WebServlet("/SubjectServlet")
public class SubjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	LearnerDao learnerDao = new LearnerDaoHibernateImpl();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SubjectServlet() {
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
		
		String subject_name = request.getParameter("subject_name");
		String class_name = request.getParameter("class_name");
		
		
			Subject subject =learnerDao.findSubjectByName(subject_name);
			
			if(subject == null) {
				subject = new Subject();
				subject.setName(subject_name);
				learnerDao.addSubject(subject);
				
				subject = learnerDao.findSubjectByName(subject_name);
			}
			
			Classroom c= learnerDao.findClassByName(class_name);
			
			if(c == null) {
				c= new Classroom();
				c.setName(class_name);
				learnerDao.addClassroom(c);
				
				c= learnerDao.findClassByName(class_name);
			
			}	
			//subject.getClassrooms().add(c);
			//c.getSubjects().add(subject);
			learnerDao.assignSubjectToClassroom(c.getId(),subject.getId());
			

		List<Subject> subjects = learnerDao.listOfSubjects();
		request.setAttribute("subjects", subjects);
		
		out.printf("Subject %s has been  added successfully.", subject_name);
		request.getRequestDispatcher("add.jsp").include(request,response);
		
		
		
		
	

}
}
