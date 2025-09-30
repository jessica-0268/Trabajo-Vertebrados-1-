/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Humano extends Vertebrado implements Mamifero {
    
    @Override
    public void respirar(){
        System.out.println("El humano respira en el aire ");
    }
    
  
    public void hablar(){
        System.out.println("el humano esta hablando ");
    }
    @Override
    public void caminar(){
        System.out.println("el humano esta caminando");
    }
    
}
