package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * SERVICIO WEB / API ENDPOINT: FormulasApiServlet
 * @description Permite la radicación digital de fórmulas médicas emitidas por la EPS para procesamiento o entrega a domicilio.
 * @urlPatterns /api/proyecto/formulas/registrar
 */
@WebServlet("/api/proyecto/formulas/registrar")
public class FormulasApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Método POST para recibir y registrar los metadatos de la fórmula médica
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        String pacienteId = request.getParameter("pacienteId");
        String numeroFormula = request.getParameter("numeroFormula");

        // Validación estricta de parámetros del servicio
        if (pacienteId == null || numeroFormula == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400 Bad Request
            out.print("{\"status\": \"error\", \"message\": \"Error de persistencia: Faltan campos obligatorios\"}");
            return;
        }

        // Respuesta exitosa de almacenamiento simulado
        response.setStatus(HttpServletResponse.SC_CREATED); // 201 Created
        out.print("{\"status\": \"success\", \"message\": \"Fórmula médica radicada con éxito en el sistema Entrega Salud\"}");
        out.flush();
        out.close();
    }
}
