package controlador;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Persona;
import modelo.Rol;

/**
 * Controlador del CU11 – Gestionar Usuarios y de sus flujos alternos
 * CU12 (crear), CU13 (actualizar) y CU14 (eliminar).
 * <p>
 */
@WebServlet("/GestionarUsuariosController")
public class GestionarUsuariosController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String VISTA_LISTAR = "/jsp/listarUsuarios.jsp";
    private static final String VISTA_NUEVO = "/jsp/nuevoUsuario.jsp";
    private static final String VISTA_ACTUALIZAR = "/jsp/actualizarUsuario.jsp";
    private static final String RUTA_LOGIN = "/AutenticacionController?ruta=iniciar";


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

    /**
     * Comprueba la precondición (bibliotecario logeado), lee el parámetro
     * "ruta" y llama al método correspondiente.
     */
    private void ruteador(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Si no la persona logeada no tiene ROl Abibliotecario, se lo envía al login.
        HttpSession session = request.getSession(false);
        boolean esBibliotecario = session != null
                && session.getAttribute("rol") == Rol.BIBLIOTECARIO;
        if (!esBibliotecario) {
            response.sendRedirect(request.getContextPath() + RUTA_LOGIN);
            return;
        }

        String ruta = request.getParameter("ruta");
        if (ruta == null) {
            ruta = "moduloGestionarUsuarios";
        }

        switch (ruta) {
            case "nuevo":
                nuevo(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "actualizar":
                actualizar(request, response);
                break;
            case "modificar":
                modificar(request, response);
                break;
            case "eliminar":
                eliminar(request, response);
                break;
            case "moduloGestionarUsuarios":
            default:
                moduloGestionarUsuarios(request, response);
                break;
        }
    }

    /** CU11, pasos 1 y 2: despliega la lista de usuarios. */
    private void moduloGestionarUsuarios(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Persona> personas = Persona.obtenerTodos();
        request.setAttribute("personas", personas);
        request.getRequestDispatcher(VISTA_LISTAR).forward(request, response);
    }

    /** CU12, pasos 1 y 2: despliega el formulario de registro vacío. */
    private void nuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(VISTA_NUEVO).forward(request, response);
    }

    /** CU12, pasos 3 y 4, y excepción 4a: registra el nuevo usuario. */
    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Persona persona = new Persona();
        persona.setCedula(parametro(request, "cedula"));
        persona.setNombre(parametro(request, "nombre"));
        persona.setApellido(parametro(request, "apellido"));
        persona.setContrasena(request.getParameter("contrasena"));
        persona.setCorreo(parametro(request, "correo"));

        if (Persona.registrarPersona(persona)) {
            request.setAttribute("mensaje", "Usuario registrado correctamente");
            moduloGestionarUsuarios(request, response);
        } else {
            // 4a. Correo duplicado: se devuelven los datos, sin la contraseña
            persona.setContrasena(null);
            request.setAttribute("mensaje", "Correo duplicado");
            request.setAttribute("persona", persona);
            request.getRequestDispatcher(VISTA_NUEVO).forward(request, response);
        }
    }

    /** CU13, pasos 1 y 2: presenta el formulario con la información del usuario. */
    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = leerId(request);
        Persona persona = Persona.obtenerPorId(id);
        if (persona == null) {
            moduloGestionarUsuarios(request, response);
            return;
        }
        request.setAttribute("persona", persona);
        request.getRequestDispatcher(VISTA_ACTUALIZAR).forward(request, response);
    }

    /** CU13, pasos 3 y 4, y excepción 4a: actualiza la información del usuario. */
    private void modificar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Persona persona = new Persona();
        persona.setId(leerId(request));
        persona.setNombre(parametro(request, "nombre"));
        persona.setApellido(parametro(request, "apellido"));
        persona.setCorreo(parametro(request, "correo"));

        if (Persona.actualizar(persona)) {
            moduloGestionarUsuarios(request, response);
        } else {
            // 4a. Correo duplicado
            request.setAttribute("mensaje", "Correo duplicado");
            request.setAttribute("persona", persona);
            request.getRequestDispatcher(VISTA_ACTUALIZAR).forward(request, response);
        }
    }

    /**
     * CU14: la primera llamada pide confirmación; la segunda, enviada por POST
     * con confirmado=si, elimina el usuario. Ambas terminan en la lista.
     * El bibliotecario no puede eliminar su propia cuenta (excepción 1a).
     */
    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = leerId(request);
        String confirmado = request.getParameter("confirmado");
        boolean confirmacion = "si".equals(confirmado) && "POST".equals(request.getMethod());
        Persona bibliotecario = (Persona) request.getSession().getAttribute("usuario");

        if (!Persona.puedeEliminar(id, bibliotecario)) {
            // 1a. Cuenta propia: no se pide confirmación ni se elimina
            request.setAttribute("error", "No puede eliminar su propia cuenta");
        } else if (confirmacion) {
            // Paso 3: eliminar y desplegar la lista actualizada
            Persona.eliminar(id, bibliotecario);
        } else {
            // Paso 2: pedir confirmación en la lista
            Persona persona = Persona.obtenerPorId(id);
            request.setAttribute("personaAEliminar", persona);
        }
        moduloGestionarUsuarios(request, response);
    }

    /** Lee un parámetro de texto sin espacios al inicio ni al final. */
    private static String parametro(HttpServletRequest request, String nombre) {
        String valor = request.getParameter(nombre);
        return valor == null ? null : valor.trim();
    }

    /** Lee el parámetro "id"; retorna -1 si falta o no es un número. */
    private static int leerId(HttpServletRequest request) {
        try {
            return Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
