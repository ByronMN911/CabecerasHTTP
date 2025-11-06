package servlet;
/*
* Autor: Byron Melo
* Fecha: 05-11-2025
* Versión: 1.0
* Descripción: Este servlet responde a peticiones GET, se encarga de mostrar los cabeceros de la
* petición, es decir metadatos como el metodo usado para hacer la petición, la URI, la URL, el contexto,
* el servlet, la ip y el puerto, devolviendo estos datos como un HTML Dinámico en la página web.
* */

//Clase que controla excepciones del servlet
import jakarta.servlet.ServletException;
//Clase que nos permite crear una anotación para el servlet en lugar de utilizar el web.xml
import jakarta.servlet.annotation.WebServlet;
//Clase base que contiene los métodos para manejar peticiones
import jakarta.servlet.http.HttpServlet;
//Clase que representa un request que es necesario como parámetro de las peticiones HTTP
import jakarta.servlet.http.HttpServletRequest;
//Clase que representa un response que es necesario como parámetro de las peticiones HTTP
import jakarta.servlet.http.HttpServletResponse;
//Controla excepciones de entrada y salida de datos
import java.io.IOException;
//Objeto que nos permite imprimir en pantalla un archivo HTML
import java.io.PrintWriter;
//Intefaz para iterar elementos
import java.util.Enumeration;

//anotación que registra el servlet en esa URL (clave de acceso).
@WebServlet("/cabeceros-request")

public class CabecerasHttpRequestServlet extends HttpServlet {
    @Override
    /*
     *El parámetro req son los datos de la petición y el parámetro resp es la respuesta
     * */
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        /*Utilizamos UTF-8 porque es una codificación unicode que puede representar
         *prácticamente todos los caracteres usados en cualquier idioma.
         */
        resp.setContentType("text/html;charset=UTF-8");
        /*
         * devuelve el metodo HTTP usado por el cliente (GET, POST, DELETE, etc)
         */
        String metodoHttp = req.getMethod();
        /*devuelve la parte de la URI que identifica el recurso en el servidor
         *Anteiormente utilizabamos .toString para convertir el retorno del metodo a un valor tipo string
         * pero este metodo ya nos devuelve un string, por lo que resulta redudante transformar un string a un string
         */
        String requestURI = req.getRequestURI();
        /*Retorna la URL completa: el protocolo, tipo de servidor, puerto y ruta (nombre del proyecto y servlet de la petición)
         *Este metodo retorna un StringBuffer: una clase mutable (puede cambiar su contenido) que sirve para construir cadenas eficientemente,
         *por lo tanto, aquí si transformamos a String porque luego lo vamos a imprimir en el HTML dinámico.
         */
        String requestURL = req.getRequestURL().toString();
        //Retorna el nombre de la aplicación en el servidor
        String contextPath = req.getContextPath();
        //Retorna la ruta del servlet dentro de la aplicación
        String servletPath = req.getServletPath();
        //devuelve la dirección IP del cliente que hizo la petición
        String ip = req.getRemoteAddr();
        //devuelve el puerto del servidor que recibió la petición
        int port = req.getServerPort();

        /*
        * Utilizamos try-with-resources ya que nos permite cerrar automáticamente el objeto PrintWriter
        * es decir, ejecuta out.close() incluso si ocurre una excepción, lo que simplifica el código y
        * evita fugas de recursos.
        * */
        try(PrintWriter out = resp.getWriter()){
            //Generar plantilla
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Manejo de cabeceros 2025-2026</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Manejo de Cabeceros</h1>");
            out.println("<ul>");
            out.println("<li> Obteniendo el método de petición: " + metodoHttp + " </li>");
            out.println("<li> Obteniendo la URI: " + requestURI + " </li>");
            out.println("<li> Obteniendo la URL: " + requestURL + " </li>");
            out.println("<li> Obteniendo el contexto: " + contextPath + " </li>");
            out.println("<li> Obteniendo el servlet: " + servletPath + " </li>");
            out.println("<li> Obteniendo la IP: " + ip + " </li>");
            out.println("<li> Obteniendo el port: " + port + " </li>");
            /*
            * Enumeration es una intefaz de iteración antigua que ofrece la API de servlet para listar cabeceras.
            * Estamos usando Enumeration ya que el metodo getHeaderNames() retorna una interfaz Enumeration como respuesta.
            * */
            Enumeration<String> headersNames = req.getHeaderNames();
            /*
            * Bucle con una condición Booleana que se pregunta si quedan más nombres de
            * cabeceras por procesar, este bucle se repite hasta que no queden elementos
            * */
            while(headersNames.hasMoreElements()){
                /* headersNames.nextElement() devuelve el siguiente nombre
                 * de cabecera almacenado en la interfaz Enumeration.
                 */
                String cabecera = headersNames.nextElement();
                //req.getHeader(cabecera) retorna el valor asociado a la cabecera de la iteración actual
                out.println("<li>" + cabecera + " : " + req.getHeader(cabecera) + "</li>");
            }
            out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
