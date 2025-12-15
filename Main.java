/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10_1;

public class Main {
    public static void main(String [] args){
        Person p=new Person("Fatima", 1234567890);
        Person.Address a=p.new Address("I-7", "B Ring", "Aligarh", "UP");
        Person.DateOfBirth d=p.new DateOfBirth("Monday", 11, 2004);
        
        p.Display(a, d);
        
    }
    
}
