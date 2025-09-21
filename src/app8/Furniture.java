/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app8;

/**
 *
 * @author Jeffrey
 */
public class Furniture {
    String id;
    String name;
    String type;
    int price;
    
    public String getID()
    {
        return this.id;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public String getType()
    {
        return this.type;
    }
    
    public int getPrice()
    {
        return this.price;
    }
    
    public Furniture(String id, String name, String type, int price)
    {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
    }
}
