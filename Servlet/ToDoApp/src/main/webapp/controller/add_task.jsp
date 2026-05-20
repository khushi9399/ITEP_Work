<%@page import="com.info.todoapp.dao.TaskDAO"%>
<jsp:useBean id="task" class="com.info.todoapp.entity.Task"></jsp:useBean>
<jsp:setProperty property="*" name="task"></jsp:setProperty>
<% 
  if(request.getMethod().equalsIgnoreCase("POST")){
	 try{
		 if(TaskDAO.save(task)){%>
		 <script>
		   window.alert("Task added successfully");
		   window.location.href="../add_task.jsp";
		 </script>	 
		<%}
		 else
			 out.print("Something went Wrong");
	} 
  catch(Exception e){
	  e.printStackTrace();
	  throw new RuntimeException(e.getMessage());
    }
  }
  else
	 response.sendRedirect("..error.jsp");
  %>