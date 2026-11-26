package clase01;

import java.util.Scanner;


public class Clase01 {


    public static void main(String[] args) {
        
        
        System.out.println("Hola mundo"); /** sout + tab*/
        
        Scanner sc = new Scanner (System.in); /** Se genera una sola vez*/
        String nombreIngresado;
        nombreIngresado = sc.nextLine();
        
        /** genero variable*/
        System.out.println("Ingrese su edad: ");
        int edad = 38;
        edad = sc.nextInt(); 
        boolean flag=true;
        double monto = 0.2;
        
        flag = false;
        monto = monto + 100;
        System.out.println("Tiene " + edad);
        
        
       
        
        System.out.println(nombreIngresado +" tiene " + edad);
        
        int proximoAño = edad + 1;
        System.out.println("El año que viene cumple " + proximoAño);
        
        
        if (edad > 18){
            System.out.println("Es mayor de edad");
        }else{
            System.out.println("Es menor de edad");
        }
        
        

    }
    
}
