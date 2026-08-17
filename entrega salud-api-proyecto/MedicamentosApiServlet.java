package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * SERVICIO WEB / API ENDPOINT: MedicamentosApiServlet
 * @description Permite a los pacientes consultar en tiempo real el stock de medicamentos de su dispensario asignado.
 * @urlPatterns /api/proyecto/medicamentos
 */
@WebServlet("/api/proyecto/medicamentos")
public class MedicamentosApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Método GET para la consulta y filtrado de medicamentos por nombre comercial
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // Captura el parámetro de búsqueda enviado desde el frontend de React
        String buscar = request.getParameter("nombre");

        // Simulación lógica de respuesta JSON del inventario de Entrega Salud
        if (buscar != null && buscar.toLowerCase().contains("acetaminofen")) {
            response.setStatus(HttpServletResponse.SC_OK); // 200 OK
            out.print("{\"medicamento\": \"Acetaminofén 500mg\", \"laboratorio\": \"Genfar\", \"stock\": 150, \"estado\": \"Disponible\"}");
        } else if (buscar != null && buscar.toLowerCase().contains("losartan")) {
            response.setStatus(HttpServletResponse.SC_OK); // 200 OK
            out.print("{\"medicamento\": \"Losartán 50mg\", \"laboratorio\": \"MK\", \"stock\": 0, \"estado\": \"No Disponible\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404 Not Found
            out.print("{\"status\": \"error\", \"message\": \"Medicamento no registrado en el inventario actual\"}");
        }
        out.flush();
        out.close();
    }
}
