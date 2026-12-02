
package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        String[] dineItems = {"Pizza", "Pasta", "Soup", "Sushi"};

        String[] onlineItems = {"Soup", "Burger", "Pasta", "Pizza"};

        Counter[] counters = new Counter[2];

        counters[0]=new DineInCounter(dineItems, sales);
        counters[1]=new OnlineCounter(onlineItems, sales);

        Thread[] threads=new Thread[2];

        for (int i=0; i<counters.length; i++) {

            threads[i]=new Thread(counters[i],counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {

            try 
            {
                threads[i].join();
            }
            catch (InterruptedException e) 
            {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("---- Day summary ----");

        int totalRejected=0;

        for (int i=0; i<counters.length; i++) 
        {

            System.out.println(
                counters[i].getName() + ": "+ counters[i].getBills()+ " bill(s), "+ counters[i].getRejected()+ " rejected, Rs. "+ counters[i].getAmount());

            totalRejected = totalRejected+counters[i].getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
