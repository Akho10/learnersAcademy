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
import com.model.Student;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	LearnerDao learnerDao = new LearnerDaoHibernateImpl();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String firstName = request.getParameter("fname");
		String lastName = request.getParameter("lname");
		String className = request.getParameter("className");
		

		Student s = new Student();
		s.setFirstName(firstName);
		s.setLastName(lastName);
		
		Classroom c = learnerDao.findClassByName(className);
		
		if(c == null) {
			c= new Classroom();
			c.setName(className);
			learnerDao.addClassroom(c);
			
			c= learnerDao.findClassByName(className);
		}
	

		//c.getStudents().add(s);
		s.setClassroom(c);
		
//		Classroom cls = learnerDao.findClassByName(className);
//		if(cls != null) {
//			System.out.println("Class is:"+cls);
//		}
		
//		if(c == null) {
//			c= new Class();
//			c.setName(className);
//		}
		
	
		
//		request.setAttribute("class",c);
//		request.setAttribute("student",s);
		
		learnerDao.addStudent(s);
//		out.printf("Student %s has been  added successfully.", firstName);
	
		
		
		//List of students
		List<Student> students= learnerDao.listOfStudents();
		
		request.setAttribute("students",students);
//		if(students != null && !students.isEmpty()) {
//			out.println("<h3>List of Students:</h3>");
//			for(Student stu: students) {
//				//request.setAttribute("student",stu);
//				out.println(stu.getFirstName() + stu.getLastName()+"<br>");
//				
//			}
		out.printf("Student %s has been  added successfully.", firstName);
			request.getRequestDispatcher("add.jsp").include(request,response);
			//request.getRequestDispatcher("add.jsp").include(request,response);
		}
//		request.getRequestDispatcher("viewStudent.jsp").include(request,response);
		

		//out.println("<a href='StudentServlet'>List of Students</a><br>");
		
		
	}


