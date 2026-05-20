import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         ArrayList<Persona> personas = new ArrayList<>();
        int opcion;
        int tipo, edad, nuevaEdad;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar");
            System.out.println("2. Mostrar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            try{
                opcion = sc.nextInt();
                sc.nextLine();
            } catch(Exception e){
                System.out.println("Error: debe ingresar solo numeros");
                sc.nextLine();
                opcion = 0;
            }


            switch (opcion){
                case 1:
                    System.out.println("\n---- RESGISTRO ----");
                    System.out.println("   1. Estudiante");
                    System.out.println("   2. Docente");
                    System.out.print("Opcion: ");
                    try{
                        tipo = sc.nextInt();
                        sc.nextLine();
                    } catch (Exception e){
                        System.out.println("Error: debe ingresar numeros");
                        sc.nextLine();
                        tipo = 0;
                    }

                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    if(nombre.trim().isEmpty()){
                        System.out.println("Campo obligatorio");
                    }
                    System.out.print("Edad: ");
                    try{
                        edad = sc.nextInt();
                        sc.nextLine();
                    } catch(Exception e){
                        System.out.println("Error: debe ingresar solo numeros");
                        sc.nextLine();
                        edad = 0;
                    }


                    if(tipo == 1){
                        System.out.print("Carrera: ");
                        String carrera = sc.nextLine();
                        Estudiante e = new Estudiante(cedula, nombre, edad, carrera);
                        personas.add(e);
                    } else if(tipo == 2){
                        System.out.print("Asignatura: ");
                        String asignatura = sc.nextLine();
                        Docente d = new Docente(cedula, nombre, edad, asignatura);
                        personas.add(d);
                    } else {
                        System.out.println("Error: Opcion invalida");
                    }
                    break;
                case 2:
                    System.out.println("\n--- PERSONAS REGISTRADAS ---");
                    if(personas.isEmpty()){
                        System.out.println("No hay registros");
                        break;
                    }
                    for(Persona p : personas){
                        p.mostrarDatos();
                    }
                    break;
                case 3:
                    System.out.println("\n--- ACTUALIZAR REGISTRO ---");
                    System.out.print("Ingrese la cedula a actualizar: ");
                    String cedulaBuscar = sc.nextLine();
                    boolean encontrado = false;
                    for(Persona p : personas){
                        if(p.getCedula().equals(cedulaBuscar)){
                            encontrado = true;
                            System.out.print("Nombre: ");
                            String nuevoNombre = sc.nextLine();
                            if(nuevoNombre.trim().isEmpty()){
                                System.out.println("Campo obligatorio");
                            }
                            System.out.print("Edad: ");
                            try{
                                nuevaEdad = sc.nextInt();
                                sc.nextLine();
                            } catch(Exception e){
                                System.out.println("Error: debe ingresar solo numeros");
                                sc.nextLine();
                                nuevaEdad = 0;
                            }

                            p.setNombreCompleto(nuevoNombre);
                            p.setEdad(nuevaEdad);
                            if(p instanceof Estudiante){
                                System.out.print("Carrera: ");
                                String nuevaCarrera = sc.nextLine();
                                ((Estudiante) p).setCarrera(nuevaCarrera);
                            }
                            if(p instanceof Docente){
                                System.out.print("Asignatura: ");
                                String nuevaAsignatura = sc.nextLine();
                                ((Docente) p).setAsignatura(nuevaAsignatura);
                            }
                            System.out.println("Registro actualizado");
                            break;
                        }
                    }
                    if(!encontrado){
                        System.out.println("Registro no encontrado");
                    }
                    break;
                case 4:
                    System.out.println("\n--- ELIMINAR REGISTRO ---");
                    System.out.print("Ingrese la cedula a eliminar: ");
                    String cedulaEliminar = sc.nextLine();
                    boolean encontradoEliminar = false;
                    for(int i = 0; i < personas.size(); i++){
                        if(personas.get(i).getCedula().equals(cedulaEliminar)){
                            encontradoEliminar = true;
                            personas.remove(i);
                            System.out.println("Registro eliminado");
                            break;
                        }
                    }
                    if(!encontradoEliminar){
                        System.out.println("Registro no encontrado");
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }

        }  while (opcion != 5);
    }
}