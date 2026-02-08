package com.example.obssweektwo.PartTwo;
import java.util.ArrayList;
import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    ArrayList<Integer> numbers = new ArrayList<Integer>();

    public void init() {
    }

    public int addRandomNumber() {
        int newNumber = generateRandomNumber();
        numbers.add(newNumber);
        return newNumber;
    }


    public String updateLastNumber() {
        int lastIndex = numbers.size() - 1;
        int oldValue = numbers.get(lastIndex);
        int newValue = generateRandomNumber();
        numbers.set(lastIndex, newValue);
        return "Eski: " + oldValue + ", Yeni: " + newValue;
    }

    //Son eleman sil ve silineni dön
    public String deleteLastNumber() {
        int removed = numbers.remove(numbers.size() - 1);
        return "Silinen sayı: " + removed;
    }

    // Liste göster
    public String listAllNumbers() {
        System.out.println("Bütün sayılar");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numbers.size(); i++) {
            sb.append("[").append(i).append("] → ").append(numbers.get(i)).append("<br>");
        }
        return sb.toString();
    }


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h3>Yeni sayı ekle: " + addRandomNumber() + "</h3>");
        out.println("<h3>Yeni sayı ekle: " + addRandomNumber() + "</h3>");
        out.println("<h3>Yeni sayı ekle: " + addRandomNumber() + "</h3>");
        /*try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/
        out.println("<h3>Son sayi güncelleme: " + updateLastNumber() + "</h3>");
        out.println("<h3>Son sayi silme: " + deleteLastNumber() + "</h3>");
        out.println("<h3>Liste:</h3>" + listAllNumbers());
        out.println("</body></html>");

    }

    private int generateRandomNumber() {
        return (int)(Math.random() * 101);
    }


    public void destroy() {

    }
}