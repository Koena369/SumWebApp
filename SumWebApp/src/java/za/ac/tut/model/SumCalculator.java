/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.model;

/**
 *
 * @author Student
 */
public class SumCalculator {
    
    private int num1;
    private int num2;

    public SumCalculator(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    
    public int calculateSum(){
        
        return num1 + num2;
    }

    
}
