package in.strikes.servlet;

import in.strikes.model.User;
import in.strikes.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet  extends HttpServlet {

    private UserService  userService = new UserService();

    @Override
    public void doPost(HttpServletRequest httpServletRequest ,
                       HttpServletResponse httpServletResponse) throws IOException {
            Integer id = Integer.parseInt(httpServletRequest.getParameter("id"));
            String name = httpServletRequest.getParameter("name");
            String email = httpServletRequest.getParameter("email");
            String mobile = httpServletRequest.getParameter("mobile");

            if(id == null || name == null ||
            email ==null || mobile == null){
                httpServletResponse.setStatus(400);
                httpServletResponse.setContentType("application/json");
                httpServletResponse.getWriter().write(
                    "{\n" +
                            "\"message\" : \"Some field is missing\"\n" +
                            "}"
                );
                }


          User user = new User(id, name , name, mobile);
           User createUser =   userService.createUser(user);


           httpServletResponse.setStatus(201);
      httpServletResponse.setContentType("application/json");
        httpServletResponse.getWriter().write(
                "{\n" +
                        "\"message\" : \"User Added successfully\"\n" +
                        "}"
        );
    }

    @Override
    public void doGet(HttpServletRequest httpServletRequest ,
                      HttpServletResponse httpServletResponse) throws IOException {

       String idParam = httpServletRequest.getParameter("id");

       if(idParam == null){
         List<User> users = userService.getAllUsers();
       }
       Integer id = Integer.parseInt(idParam);

      User user = userService.getUserById(id);


//      if(){
//          httpServletResponse.setStatus(404);
//          httpServletResponse.setContentType("application/json");
//
//      }

//        httpServletResponse.setStatus(200);
//        httpServletResponse.setContentType("application/json");
//        httpServletResponse.getWriter().write(
//
//        );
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
