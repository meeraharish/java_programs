package com.meera.classes;

import java.util.*;
public class Exceptions1{
    public static void main(String[] args){
        try{
            int count=args.length;
            Scanner sc=new Scanner(System.in);
            System.out.println("enter n1");
            int n1=sc.nextInt();
            int n2=n1/count;
            int a[]={1,2};
            a[43]=6;
            
        }catch(ArithmeticException e){
            System.out.println("error: "+e);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("error: "+e);
        }catch(Exception e){
            System.out.println("excpetion occured");
        }
        finally{
            System.out.println("exiting try block");
        }
    }
}