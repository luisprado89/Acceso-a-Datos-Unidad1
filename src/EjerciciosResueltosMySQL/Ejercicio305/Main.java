package EjerciciosResueltosMySQL.Ejercicio305;

/**
 * Ejercicio 305
 *
 * Desarrolla una aplicación, siguiendo el patrón MVC, que sume dos números y muestre el resultado. Para ello puedes utilizar el siguiente proyecto como plantilla.
 * TODO
 *
 * En el proyecto de plantilla hay comentarios marcados con la palabra TODO que indica lo que habría que hacer.
 */
public class Main {
    public static void main(String[] args) {
        // el modelo:
        Modelo modelo = new Modelo();
        // la vista:
        Vista vista = new Vista();
        // y el control:
        Controlador control = new Controlador (vista, modelo);
        // y arranca la interfaz (vista):
        vista.arranca();
        // configura la vista
        vista.setControlador(control);

    }
}
