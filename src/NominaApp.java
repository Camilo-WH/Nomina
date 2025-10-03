

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class NominaApp {
    public static void main(String[] args) {
        List();

    }


    public static void List(){
        Scanner teclado = new Scanner(System.in);
        List<Empleado> empleados = new ArrayList<>();
       Vendedor v1 = new Vendedor("","",0,0,0);
        Gerente g1 = new Gerente("","",0,0,0);
        Empleado s1 = new Empleado("", "", 0);
        boolean x=true;
        int opcion,promedio,contadorVendedor=0,contadorGerente=0;
        double sumaNomina=0,promedioVendedor=0,promedioGerente=0,promedioBase=0,salario=0;
        String cantidad;


        do{
            System.out.println("1. Registrar Vendedor");
            System.out.println("2. Registrar Gerente");
            System.out.println("3. Listar empleados");
            System.out.println("4. Calcular nómina total");
            System.out.println("5. Mostrar empleado con mayor salario");
            System.out.println("6. Calcular salario promedio");
            System.out.println("7. Buscar empleado por ID");
            System.out.println("8. Mostrar cantidad de Vendedores y Gerentes");
            System.out.println("0. Salir ");
            opcion =teclado.nextInt();
            switch (opcion) {

                case 0:
                    x = false;
                    break;
                case 1:
                    System.out.println("Ingrese el ID de el vendedor");
                    v1.setId(teclado.next());
                    System.out.println("Ingrese el nombre de el vendedor");
                    v1.setNombre(teclado.next());
                    System.out.println("Ingrese el salario base");
                    v1.setSalarioBase(teclado.nextDouble());
                    System.out.println("Ingrese la cantidad de ventas mensuales");
                    v1.setVentasMensuales(teclado.nextDouble());
                    empleados.add(v1);
                    break;
                case 2:
                    System.out.println("Ingrese el ID de el gerente");
                    g1.setId(teclado.next());
                    System.out.println("Ingrese el nombre de el gerente");
                    g1.setNombre(teclado.next());
                    System.out.println("Ingrese el salario base");
                    g1.setSalarioBase(teclado.nextDouble());
                    System.out.println("Ingrese el Bono");
                    g1.setBonoFijo(teclado.nextDouble());
                    empleados.add(g1);
                    contadorVendedor+=1;
                    contadorGerente+=1;
                    break;

                case 3:
                    for (Empleado e : empleados) {
                        System.out.println(e.info());
                    }
                    break;
                case 4:

                    for (Empleado e : empleados) {
                        sumaNomina += e.calcularSalario();
                    }
                    break;
                case 5:
                    for (Empleado e : empleados) {
                        if (salario<e.calcularSalario()) {
                            salario= e.calcularSalario();



                        }

                    }
                    for (Empleado e : empleados){

                        if (salario==e.calcularSalario()) {
                            System.out.println(e.info());


                        }

                    }


                    break;

                case 6:
                    for (Empleado e : empleados) {
                        promedioBase += e.calcularSalario();
                    }
                    promedioBase = promedioBase/empleados.size();
                    break;

                case 7:
                    System.out.println("Ingrese el ID de el empleado que desea buscar");
                    cantidad=teclado.next();
                    for (Empleado e : empleados) {
                        System.out.println(e);
                        if(cantidad==e.getId()){

                        }

                    }


                    break;
                case 8:
                    System.out.println("El total de vendedores es: " + contadorVendedor);
                    System.out.println("El total de Gerentes es: " + contadorGerente);
                    break;


            }



        }while (x);





    }

}