/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Vertebrado {
    

   
    
    
    public void respirar(){
        
    }

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Mamifero h= new Humano();
        Humano h1= new Humano();
        h.caminar();
        h1.hablar();
        Mamifero perro= new Perro();
        perro.caminar();
        Vertebrado perro2= new Perro();
        perro2.respirar();
        Reptil lagarto= new Lagarto();
        lagarto.nadar();
        lagarto.caminar();
        Vertebrado lagarto2= new Lagarto();
        lagarto2.respirar();
        
        
    }
}
