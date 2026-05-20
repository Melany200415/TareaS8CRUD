##        Escuela Politecnica Nacional 
##                  Esfot 
## TareaS8CRUD

# Sistema CRUD Institución Educativa

## Información del estudiante
Nombre: Perugachi Toapanta Melany Brillith  
Asignatura: Programación Orientada a Objetos  
Tema: Herencia, ArrayList, CRUD y manejo de excepciones  

---

## Descripción del proyecto

Este proyecto consiste en el desarrollo de un sistema en consola en Java que permite gestionar personas de una institución educativa.

El sistema administra dos tipos de usuarios:
- Estudiantes
- Docentes  

Se aplican conceptos de Programación Orientada a Objetos como herencia, encapsulamiento y polimorfismo, además del uso de estructuras dinámicas como ArrayList y operaciones CRUD.

---

## Objetivos

- Aplicar herencia entre clases  
- Implementar un sistema CRUD en Java  
- Utilizar ArrayList para almacenamiento dinámico  
- Manejar errores con excepciones (try-catch)  
- Validar datos ingresados por el usuario  

---

## Estructura del sistema

### Clase Persona
Clase base que contiene:
- Cédula  
- Nombre completo  
- Edad  

---

### Clase Estudiante (Hereda de Persona)
Atributo adicional:
- Carrera  

---

### Clase Docente (Hereda de Persona)
Atributo adicional:
- Asignatura  

---

### Clase Main
Contiene:
- ArrayList<Persona>  
- Métodos CRUD:
  - registrarEstudiante()
  - registrarDocente()
  - mostrar()
  - actualizar()
  - eliminar()

---

## Funcionalidades (CRUD)

| Operación | Descripción |
|----------|------------|
| CREATE | Registrar estudiantes y docentes |
| READ | Mostrar todos los registros |
| UPDATE | Actualizar información por cédula |
| DELETE | Eliminar un registro con confirmación |

---

## Validaciones implementadas

- Campos vacíos  
- Edad mayor a 0  
- Entrada de números válida  
- Confirmación antes de eliminar  
- Manejo de errores con try-catch  

---

## Reto adicional implementado

Confirmación antes de eliminar un registro.

Se solicita al usuario confirmar la acción antes de eliminar, evitando errores o pérdida de información.

---

## Conceptos aplicados

### Herencia
Permite que Estudiante y Docente hereden atributos y métodos de Persona.

### Encapsulamiento
Uso de atributos privados con getters y setters.

### Polimorfismo
Se sobrescribe el método mostrarDatos() en cada subclase.

### ArrayList
Se usa para almacenar objetos dinámicamente.

### Try-Catch
Permite manejar errores sin que el programa se cierre.

---

## Ejecución del programa

El sistema presenta el siguiente menú:

1. Registrar Estudiante  
2. Registrar Docente  
3. Mostrar Registros  
4. Actualizar Persona  
5. Eliminar Persona  
0. Salir  

---

## Diagrama UML

El sistema incluye un diagrama UML que representa:
- Clase Persona (padre)  
- Clases Estudiante y Docente (herencia)  
- Clase Main  

