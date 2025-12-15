/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10_1;

class Person {
    String Name;
    int Phone;
    
    Person(String Name,int Phone){
        this.Name=Name;
        this.Phone=Phone;
    }
    
    class Address{
        String HouseNo;
        String Street;
        String City;
        String State;
        
        Address(String HouseNo, String Street, String City, String State){
            this.HouseNo=HouseNo;
            this.Street=Street;
            this.City=City;
            this.State=State;
        }
        
        void DisplayAddr(){
            System.out.println("House Number of the Person is "+HouseNo);
            System.out.println("Located on the Street "+Street);
            System.out.println("in the City of "+City);
            System.out.println("in the State of "+State);        
        }
    }
    
    class DateOfBirth{
        String Day;
        int Month;
        int Year;
    
        DateOfBirth(String d, int m, int y){
            Day=d;
            Month=m;
            Year=y;
        }
        
        void DisplayDOB(){
            System.out.println("Person wa sborn on day "+Day);
            System.out.println("in the month of "+Month);
            System.out.println("in the year of "+Year);
        }
    }
    void Display(Address addr, DateOfBirth DOB){
        System.out.println("Name of the person is "+Name);
        System.out.println("Phone Number of the person is "+Phone);
        addr.DisplayAddr();
        DOB.DisplayDOB();
    }
}
