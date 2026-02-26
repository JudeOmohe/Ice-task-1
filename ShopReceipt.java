/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shopreceipt;

import java.util.Scanner;

public class ShopReceipt {
public static void main(String[] args) {
Scanner inputObject = new Scanner(System.in);
String Customername;
String Itemname;
double Priceofitem;
int Quantitypurchased;
System.out.println("Customer: ");
Customername = inputObject.next();
System.out.println("Item: ");
Itemname = inputObject.next();
System.out.println("Price: ");
Priceofitem = inputObject.nextDouble();
System.out.println("Quanity: ");
Quantitypurchased = inputObject.nextInt();
double sum = Priceofitem * Quantitypurchased;
System.out.println("Total: " + sum);







 
    }
}
