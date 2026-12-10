/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interview_preparation;

/**
 *
 * @author VINAYAK PATIL
 */
public class fibonacciSeries {
    public static void main(String args []){
        
        int n1=0;
        int n2=1;
        int sum=0;
        
        System.out.println(n1+" "+n2);
        
        for(int i=1;i<10;i++){
            sum=n1+n2;
            
            System.out.println(sum);
            n1=n2;
            n2=sum;
        }
        
    }
    
}
