package InstitucionEducativa;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Persona> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = -1;

        do {
            try {
                System.out.println("====== SISTEMA ======");
                System.out.println("1. Registrar Estudiante");
                System.out.println("2. Registrar Docente");
                System.out.println("3. Mostrar Registros");
                System.out.println("4. Actualizar Persona");
                System.out.println("5. Eliminar Persona");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        registrarEstudiante();
                        break;
                    case 2:
                        registrarDocente();
                        break;
                    case 3:
                        mostrar();
                        break;
                    case 4:
                        actualizar();
                        break;
                    case 5:
                        eliminar();
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Error: opción inválida.Intente nuevamente");
                }

            } catch (Exception e) {
                System.out.println("Error: debe ingresar solo números.");
            }

        } while (opcion != 0);
    }

    // CREATE(Crear)
    static void registrarEstudiante() {
        System.out.print("Ingrese su numero de cédula: ");
        String cedula = sc.nextLine();
        if (cedula.isEmpty()) {
            System.out.println("Campo obligatorio.");
            return;
        }


        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        if (nombre.isEmpty()) {
            System.out.println("Campo obligatorio.");
            return;
        }

        try {
            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            if (edad <= 0) {
                System.out.println("Error: la edad debe ser mayor a 0.");
                return;
            }

            System.out.print("Carrera: ");
            String carrera = sc.nextLine();
            if (carrera.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            lista.add(new Estudiante(cedula, nombre, edad, carrera));

        } catch (Exception e) {
            System.out.println("Error: debe ingresar solo números.");
        }
        System.out.println("Registro Correcto");
    }

    static void registrarDocente() {
        System.out.print("Cédula: ");
        String cedula = sc.nextLine();

        if (cedula.isEmpty()) {
            System.out.println("Campo obligatorio.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        if (nombre.isEmpty()) {
            System.out.println("Campo obligatorio.");
            return;
        }

        try {
            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            if (edad <= 0) {
                System.out.println("Error: la edad debe ser mayor a 0.");
                return;
            }

            System.out.print("Asignatura: ");
            String asignatura = sc.nextLine();
            if (asignatura.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }
            lista.add(new Docente(cedula, nombre, edad, asignatura));

        } catch (Exception e) {
            System.out.println("Error: debe ingresar solo números.");
        }
        System.out.println("Registro Correcto");
    }

    //  READ(Leer)
    static void mostrar() {
        if (lista.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }

        for (Persona p : lista) {
            p.mostrarDatos();
            System.out.println("------------------");
        }
    }

    //  UPDATE(actualizar)
    static void actualizar() {
        System.out.print("Ingrese cédula: ");
        String cedula = sc.nextLine();

        for (Persona p : lista) {
            if (p.getCedula().equals(cedula)) {

                System.out.print("Nuevo nombre: ");
                String nuevoNombre = sc.nextLine();

                if (nuevoNombre.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }
                p.setNombreCompleto(nuevoNombre);

                try {
                    System.out.print("Nueva edad: ");
                    int nuevaEdad= Integer.parseInt(sc.nextLine());

                    if (nuevaEdad <= 0) {
                        System.out.println("Error: la edad invalida");
                        return;
                    }
                    p.setEdad(nuevaEdad);


                    if (p instanceof Estudiante) {
                        System.out.print("Nueva carrera: ");
                        ((Estudiante) p).setCarrera(sc.nextLine());
                    } else if (p instanceof Docente) {
                        System.out.print("Nueva asignatura: ");
                        ((Docente) p).setAsignatura(sc.nextLine());
                    }

                } catch (Exception e) {
                    System.out.println("Error: edad inválida.");
                }
                System.out.println("Actualización correcto");
                return;
            }
        }

        System.out.println("Registro no encontrado.");
    }

    //  DELETE(Borrar)
    static void eliminar() {
        System.out.print("Ingrese cédula: ");
        String cedula = sc.nextLine();
        System.out.print("¿Está seguro de eliminar? (si/no): ");
       //Reto  confirmacion antes de hacer la eliminacion
        //Para evitar eliminaciones accidentales y le pido al usuari
        // o que confirme que accion se puede tomar si o no
        // el equalsIgnoreCase validar la respuesta (si)--> es lo que va a leer el metodo
        // si el usuario no confirma se va a cancelar y regresa al menu

        String confirmacion = sc.nextLine();

        if (!confirmacion.equalsIgnoreCase("si")) {
            System.out.println("Operación cancelada.");
            return;
        }
// buscar la cedula lo va eliminar tomando en cuenta la confirmacion y retorna al menu
        // Inicializo con una variable  para buscar y saber si lo encontro y lo elimina
        boolean eliminado = false;
// va a buscar en toda la lista de los registro de la cedula
        for (int i = 0; i < lista.size(); i++) {
            // compara la cedula con la que ingreso para eliminar
            if (lista.get(i).getCedula().equals(cedula)) {
                // si encuentra coincidencias con la cedula se elimina
                lista.remove(i);
                eliminado = true;
                break; // sale del ciclo
            }
        }
        if (eliminado) {
            System.out.println("Registro eliminado.");
        } else {
            System.out.println("Registro no encontrado.");
        }
    }
}