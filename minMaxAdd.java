/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10_3;

public class minMaxAdd {
    int minMaxAdd(int a, int b){
        if(a>b)
            System.out.println("Min= "+b+"Max"+a);
        else
            System.out.println("Min= "+a+"max= "+b);
        System.out.println("The sum is=");
        return a+b;
    }
    double minMaxAdd(double a, double b){
        if(a>b)
            System.out.println("Min= "+b+" Max"+a);
        else
            System.out.println("Min= "+a+" max= "+b);
        System.out.println("The sum is=");
        return a+b;
    }
    void minMaxAdd(char a, char b){
        if(a>b)
            System.out.println("Min= "+b+" Max"+a);
        else
            System.out.println("Min= "+a+" max= "+b);
        int sum=a+b;
        System.out.println("The sum is="+sum);
    }
    public static void main(String[] args){
        minMaxAdd m=new minMaxAdd();
        System.out.println(m.minMaxAdd(12, 7));
        System.out.println(m.minMaxAdd(12.5, 6.5));
        m.minMaxAdd('a', 'c');
    }
}
