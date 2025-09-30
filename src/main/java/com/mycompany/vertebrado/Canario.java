/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Canario extends Vertebrado implements Ave {
    
    @Override
    public void volar(){
        System.out.println("El canario esta volando");
    }
    
    @Override
    public void respirar (){
        System.out.println("El canario respira en el aire");
    }
    
}
