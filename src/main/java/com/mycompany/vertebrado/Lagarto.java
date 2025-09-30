/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Lagarto extends Vertebrado implements Reptil {
    
   @Override 
    public void nadar(){
        System.out.println("El lagarto esta nadando");
    }
    
    @Override
    public void caminar(){
        System.out.println("el lagarto esta caminando");
    }
    
    @Override
    public void respirar (){
        System.out.println("El lagarto respira en el aire");
    }
    
}
