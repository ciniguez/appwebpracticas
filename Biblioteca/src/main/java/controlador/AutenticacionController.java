package controlador;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Persona;
import modelo.Rol;


/**
 * Controlador del CU01 – Autenticarse.
 * <p>
 * Solo se comunica con {@link PersonaService}, nunca con el Repository.
 */
@WebServlet("/AutenticacionController")
public class AutenticacionController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String VISTA_LOGIN = "/jsp/login.jsp";
    private static final String VISTA_CATALOGO = "/jsp/catalogo.jsp";
    private static final String CONTROL_GESTION_USUARIOS = "GestionarUsuariosController";
    private static final String MENSAJE_ERROR = "Correo o contraseña incorrectos";


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ruteador(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ruteador(request, response);
    }

    /** Lee el parámetro "ruta" y llama al método correspondiente. */
    private void ruteador(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ruta = request.getParameter("ruta");
        if (ruta == null) {
            ruta = "iniciar";
        }

        switch (ruta) {
            case "ingresar":
                ingresar(request, response);
                break;
            case "iniciar":
            default:
                iniciar(request, response);
                break;
        }
    }

    /** Pasos 1 y 2: despliega la vista login.jsp. */
    private void iniciar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(VISTA_LOGIN).forward(request, response);
    }

    /**
     * Pasos 3 a 5 y excepción 4a: valida el correo, autentica y abre la zona
     * privada.
     */
    private void ingresar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        // Paso 4: el correo debe existir y no estar duplicado
        boolean correoValido = Persona.validarCorreo(correo);

        Persona personaAutenticada = null;
        if (correoValido) {
            personaAutenticada = Persona.validar(correo, clave);
        }

        if (personaAutenticada != null) {
            // Flujo principal: crear la sesión y abrir el panel del rol (paso 5)
            crearSesion(request, personaAutenticada);
            redirigirPanel(request, response, personaAutenticada);

        } else {
            // 4a. Credenciales incorrectas: mensaje genérico y reintento
            request.setAttribute("mensaje", MENSAJE_ERROR);
            request.setAttribute("correo", correo);
            request.getRequestDispatcher(VISTA_LOGIN).forward(request, response);
        }
    }

    /** Crea la sesión del usuario, guarda la persona y su rol, y la retorna. */
    private HttpSession crearSesion(HttpServletRequest request, Persona personaAutenticada) {
        HttpSession session = request.getSession(true);
        session.setAttribute("usuario", personaAutenticada);
        session.setAttribute("rol", personaAutenticada.getRol());
        return session;
    }

    private void redirigirPanel(HttpServletRequest request, HttpServletResponse response, Persona personaAutenticada)
            throws ServletException, IOException {
        String destino = personaAutenticada.getRol() == Rol.BIBLIOTECARIO
                ? CONTROL_GESTION_USUARIOS
                : VISTA_CATALOGO;
        request.getRequestDispatcher(destino + "?ruta=moduloGestionarUsuarios").forward(request, response);
        // response.sendRedirect(request.getContextPath() + destino);
    }
}
