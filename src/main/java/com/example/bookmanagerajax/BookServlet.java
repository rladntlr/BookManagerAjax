package com.example.bookmanagerajax;

import java.io.IOException;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dao.BookDao;
import dto.BookDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// Ajax 를 이용한 데이터 서비스
// JSP forwarding X, JSON 데이터 응답
@WebServlet("/books/*")
public class BookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // content-type 을 application/json, utf-8 encoding 처리
        response.setContentType("application/json; utf-8");
        String job = request.getRequestURI().substring(request.getContextPath().length());
        switch(job) {
            case "/books/list" : listBook(request, response); break;
            case "/books/detail" : detailBook(request, response); break;
            case "/books/insert" : insertBook(request, response); break;
            case "/books/update" : updateBook(request, response); break;
            case "/books/delete" : deleteBook(request, response); break;
        }
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
    private void listBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        BookDao bookDao = new BookDao();
        List<BookDto> bookList = bookDao.listBook(); // model 준비
        System.out.println(bookList);
        // 아래 jsp 포워딩 대신 List<BookDto> 를 json 으로 응답
        // Java Object -> json 문자열 변경 Library
//      request.setAttribute("bookList", bookList);
//      request.getRequestDispatcher("/bookList.jsp").forward(request, response); // jsp 포워딩
        Gson gson = new Gson();
        String jsonStr = gson.toJson(bookList); // List<BookDto> -> JSON 문자열로 변경
        System.out.println(jsonStr);
        response.getWriter().write(jsonStr); // JSON 문자열을 응답
    }

    private void detailBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        BookDao bookDao = new BookDao();
        // bookId parameter
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        BookDto bookDto = bookDao.detailBook(bookId); // model 준비
        System.out.println(bookDto);
        Gson gson = new Gson();
        String jsonStr = gson.toJson(bookDto);
        System.out.println(jsonStr);
        response.getWriter().write(jsonStr);
    }

    private void insertBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        BookDao bookDao = new BookDao();
        // bookId, bookName, publisher, price parameter => BookDto
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        String bookName = request.getParameter("bookName");
        String publisher = request.getParameter("publisher");
        int price = Integer.parseInt(request.getParameter("price"));

        BookDto bookDto = new BookDto(bookId, bookName, publisher, price);
        int ret = bookDao.insertBook(bookDto); // model 준비
        System.out.println(ret);

        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        // 작업의 성공, 실패를 json 으로 응답
        if( ret == 1 ) {
            jsonObject.addProperty("result", "success");
        }else {
            jsonObject.addProperty("result", "fail");
        }

        String jsonStr = gson.toJson(jsonObject);
        System.out.println(jsonStr);
        response.getWriter().write(jsonStr);
    }

    private void updateBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        BookDao bookDao = new BookDao();
        // bookId, bookName, publisher, price parameter => BookDto
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        String bookName = request.getParameter("bookName");
        String publisher = request.getParameter("publisher");
        int price = Integer.parseInt(request.getParameter("price"));

        BookDto bookDto = new BookDto(bookId, bookName, publisher, price);
        int ret = bookDao.updateBook(bookDto); // model 준비
        System.out.println(ret);
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        // 작업의 성공, 실패를 json 으로 응답
        if( ret == 1 ) {
            jsonObject.addProperty("result", "success");
        }else {
            jsonObject.addProperty("result", "fail");
        }

        String jsonStr = gson.toJson(jsonObject);
        System.out.println(jsonStr);
        response.getWriter().write(jsonStr);
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        BookDao bookDao = new BookDao();
        // bookId parameter
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        int ret = bookDao.deleteBook(bookId); // model 준비
        System.out.println(ret);
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        // 작업의 성공, 실패를 json 으로 응답
        if( ret == 1 ) {
            jsonObject.addProperty("result", "success");
        }else {
            jsonObject.addProperty("result", "fail");
        }

        String jsonStr = gson.toJson(jsonObject);
        System.out.println(jsonStr);
        response.getWriter().write(jsonStr);
    }
}