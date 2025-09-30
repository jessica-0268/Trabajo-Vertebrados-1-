/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vertebrado;

/**
 *
 * @author jessi
 */
public class Rana extends Vertebrado implements Anfibio {
    
    @Override
    public void nadar(){
        System.out.println("la rana esta nadando ");
    }
    
    @Override
    public void caminar(){
        System.out.println("La rana esta caminando");
    }
    
    @Override
    public void respirar (){
        System.out.println("La rana respira dentro y fuera del agua");
    }
    
    
}
