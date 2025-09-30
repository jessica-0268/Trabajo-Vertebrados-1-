/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class PezPlata extends Vertebrado implements Pez {
    
    @Override
    public void respirar(){
        System.out.println("el pez respira bajo el agua");
    }
    
    @Override
    public void nadar(){
        System.out.println("el pez esta nadando ");
    }
    
    
}
