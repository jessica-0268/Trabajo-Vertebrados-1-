/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Perro extends Vertebrado implements Mamifero  {
    @Override
    public void respirar(){
        System.out.println("El perro respira en el aire ");
    }
  
    
    @Override
    public void caminar(){
        System.out.println("el perro esta caminando");
    }
    
}
