package servlets;

import modelo.Calculadora;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CalculadoraServlet")
public class CalculadoraServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String numero1 = request.getParameter("num1");
        String numero2 = request.getParameter("num2");
        String operacion = request.getParameter("operacion");

        double n1 = Double.parseDouble(numero1);
        double n2 = Double.parseDouble(numero2);

        Calculadora calc = new Calculadora();
        double resultado = calc.calcular(n1, n2, operacion);

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Resultado</h2>");
        out.println("El resultado es: " + resultado);
        out.println("<br><br>");
        out.println("<a href='calculadora.html'>Volver</a>");
        out.println("</body></html>");
    }
}
