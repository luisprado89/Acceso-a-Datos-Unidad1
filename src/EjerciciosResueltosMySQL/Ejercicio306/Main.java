package EjerciciosResueltosMySQL.Ejercicio306;

import java.sql.SQLException;

/**
 * Ejercicio 306
 *
 * Desarrolla una aplicación, siguiendo el patrón MVC, que muestre los datos de un empleado con un número determinado. Para ello puedes utilizar el siguiente proyecto como plantilla.
 * TODO
 *
 * En el proyecto de plantilla hay comentarios marcados con la palabra TODO que indica lo que habría que hacer.
 */
public class Main {

    public static void main(String[] args) throws SQLException {
        // el modelo:
        Modelo modelo = new Modelo();
        // la vista:
        Vista vista = new Vista();
        // y el control:
        Controlador control = new Controlador (vista, modelo);
        // y arranca la interfaz (vista):
        vista.arrancar();
        // configura la vista
        vista.setControlador(control);
    }
}
