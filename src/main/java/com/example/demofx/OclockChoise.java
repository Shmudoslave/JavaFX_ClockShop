package com.example.demofx;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import java.util.Random;

import java.util.*;

import static java.util.Collection.*;

public class OclockChoise
{
    Random rand = new Random();
    Scanner scan = new Scanner(System.in);
    String Name;
    double price;
    int hours;
    int minutes;

    OclockChoise(String name, double Price)
    {
        this.Name = name;
        this.price = Price;
        this.hours = rand.nextInt(24);
        this.minutes = rand.nextInt(60);
        if (minutes < 10)
        {
            String m = "0" + Integer.toString(minutes);
            this.minutes = Integer.parseInt(m);
        }
    }
    public String getName()
    {
        return Name;
    }
    private void setName(String n)
    {
        this.Name = n;
    }
    public double getPrice()
    {
        return price;
    }
    private void setPrice(double p)
    {
        this.price = p;
    }
    public int getHours() {
        return hours;
    }
    public void setHours(int h)
    {
        this.hours = h;
    }
    public int getMinutes()
    {
        return minutes;
    }
    public void setMinutes(int m)
    {
        this.minutes = m;
    }


    public void findMax(List<OclockChoise> oc, Label l)
    {
        double max = 0;
        String nameMax = "NULL";
        for (OclockChoise items: oc)
        {
            if(items.getPrice() >= max)
            {
                max = items.getPrice();
                nameMax = items.getName();
            }
        }
        l.setText("Самые дорогие часы: " + nameMax + " - " + max + "$");
        //System.out.println("Самые дорогие часы: = " + nameMax + " - " + max + "$");
    }
    public void OftenOclock(List<OclockChoise> oc, Label l)
    {
        double count = 0;
        double fullPrice = 0.0;
        for (OclockChoise ocs : oc)
        {
            count++;
            fullPrice += ocs.getPrice();
        }
        double OfOc = fullPrice / count;
        double onPrice = 0.0;
        String Name = "NULL";
        for (OclockChoise ocs : oc)
        {
            if(ocs.getPrice() >= OfOc - 2.0 && ocs.getPrice() <= OfOc + 2.0)
            {
                Name = ocs.getName();
                onPrice = ocs.getPrice();
            }
        }
        l.setText("Самые ходовые часы: " + Name + " - " + onPrice + "$");
    }
}