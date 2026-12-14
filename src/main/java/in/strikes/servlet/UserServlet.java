package in.strikes.servlet;

import in.strikes.model.User;
import in.strikes.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserServlet  extends HttpServlet {

    private UserService  userService = new UserService();

    @Override
    public void doPost(HttpServletRequest httpServletRequest ,
                       HttpServletResponse httpServletResponse){
            Integer id = Integer.parseInt(httpServletRequest.getParameter("id"));
            String name = httpServletRequest.getParameter("name");
            String email = httpServletRequest.getParameter("email");
            String mobile = httpServletRequest.getParameter("mobile");

            if(id == null || name == null ||
            email ==null || mobile == null){

            }

          User user = new User(id, name , name, mobile);
           User createUser =   userService.createUser(user);


    }
    @Override
    public void doGet(HttpServletRequest httpServletRequest ,
                      HttpServletResponse httpServletResponse){


    }
    @Override
    public void doPut(HttpServletRequest httpServletRequest ,
                      HttpServletResponse httpServletResponse){

    }
    @Override
    public void doDelete(HttpServletRequest httpServletRequest ,
                         HttpServletResponse httpServletResponse){

    }
}
